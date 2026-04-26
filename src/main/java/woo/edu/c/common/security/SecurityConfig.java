package woo.edu.c.common.security;

import java.util.Map;

import javax.inject.Inject;
import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.builders.WebSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.config.oauth2.client.CommonOAuth2Provider;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.oauth2.client.registration.ClientRegistration;
import org.springframework.security.oauth2.client.registration.ClientRegistrationRepository;
import org.springframework.security.oauth2.client.registration.InMemoryClientRegistrationRepository;
import org.springframework.security.oauth2.client.web.DefaultOAuth2AuthorizationRequestResolver;
import org.springframework.security.oauth2.client.web.OAuth2AuthorizationRequestResolver;
import org.springframework.security.oauth2.core.AuthorizationGrantType;
import org.springframework.security.oauth2.core.ClientAuthenticationMethod;
import org.springframework.security.oauth2.core.endpoint.OAuth2AuthorizationRequest;
import org.springframework.security.oauth2.core.endpoint.OAuth2ParameterNames;
import org.springframework.security.oauth2.core.oidc.IdTokenClaimNames;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.stereotype.Component;

import lombok.RequiredArgsConstructor;
import woo.edu.c.common.security.auth.CustomOAuth2UserService;
import woo.edu.c.common.security.auth.handler.OAuth2SuccessHandler;
import woo.edu.c.common.security.token.JwtAuthenticationFilter;
import woo.edu.c.common.security.token.JwtTokenProvider;
import woo.edu.c.dao.MemberDao;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
@PropertySource("classpath:application-springsecurity.properties")
public class SecurityConfig extends WebSecurityConfigurerAdapter {

    @Value("${google.client.id}")
    private String googleClientId;

    @Value("${google.client.secret}")
    private String googleClientSecret;
    
    @Value("${google.redirect.uri}")
    private String googleRedirectUri;
    
    @Value("${kakao.client.id}")
    private String kakaoClientId;

    @Value("${kakao.redirect.uri}")
    private String kakaoRedirectUri;
    
    private final JwtTokenProvider jwtTokenProvider;
    private final CustomOAuth2UserService customOAuth2UserService;
    private final OAuth2SuccessHandler oAuth2SuccessHandler;
    private final MemberDao memberDao;
    
    @Bean
    public ClientRegistrationRepository clientRegistrationRepository() {
        return new InMemoryClientRegistrationRepository(
        		this.googleClientRegistration(),
        		this.kakaoClientRegistration());
    }

    // 2. 구글 연동 상세 스펙 세팅 -- 구글은 여기서 더 줄일수 있는데 일단 수동으로 적고 카카오는 다 적어야함
    private ClientRegistration googleClientRegistration() {
        return ClientRegistration.withRegistrationId("google")
            .clientId(googleClientId)
            .clientSecret(googleClientSecret)
            .clientAuthenticationMethod(ClientAuthenticationMethod.BASIC)
            .authorizationGrantType(AuthorizationGrantType.AUTHORIZATION_CODE)
            .redirectUriTemplate("{baseUrl}/login/oauth2/code/{registrationId}") 
            .scope("profile", "email")
            .authorizationUri("https://accounts.google.com/o/oauth2/v2/auth")
            .tokenUri("https://oauth2.googleapis.com/token")
            .userInfoUri("https://www.googleapis.com/oauth2/v3/userinfo")
            .userNameAttributeName("sub") 
            .clientName("Google")
            .build();
    }
    
    // 카카오 연동 상세 스펙 세팅 현재 비밀번호는 안씀
    private ClientRegistration kakaoClientRegistration() {
        return ClientRegistration.withRegistrationId("kakao")
            .clientId(kakaoClientId)
            .clientAuthenticationMethod(ClientAuthenticationMethod.POST) // 카카오는 POST 권장
            .authorizationGrantType(AuthorizationGrantType.AUTHORIZATION_CODE)
            .redirectUriTemplate("{baseUrl}/login/oauth2/code/{registrationId}")
            .scope("profile_nickname", "account_email") // 카카오 내 설정과 일치해야 함
            .authorizationUri("https://kauth.kakao.com/oauth/authorize")
            .tokenUri("https://kauth.kakao.com/oauth/token")
            .userInfoUri("https://kapi.kakao.com/v2/user/me")
            .userNameAttributeName("id") // 카카오의 고유 식별자 키값은 id
            .clientName("Kakao")
            .build();
    }
    
    @Override
    protected void configure(HttpSecurity http) throws Exception {
        http.csrf().disable()
            .sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS) // 세션 안 씀
            .and()
            .authorizeRequests()
            	.antMatchers("/", "/login/**", "/oauth2/**", "/board/**", "/resources/**", "/api/auth/login", "/schedule/**", "/favicon.ico").permitAll()
            	.antMatchers("/api/auth/check-email").permitAll()
            	.antMatchers("/api/auth/registerLocal").permitAll()
            	.antMatchers("/auth/kakao/login","/api/auth/kakao/callback").permitAll()
            	// 대신 실제 데이터를 가져오는 API는 인증을 강화합니다.
            	.antMatchers("/api/**").authenticated()
                .anyRequest().authenticated()
            .and()
            .formLogin()
            	.loginPage("/board/home")
            	//jsp로그인 창에서 연결 로그인 버튼 누를시 진행
            	.loginProcessingUrl("/loginProcess")
            	.usernameParameter("userId")
            	.passwordParameter("userPw")
            	.successHandler(oAuth2SuccessHandler)
            .and()
            .oauth2Login()
            	.clientRegistrationRepository(clientRegistrationRepository())
            	.authorizationEndpoint()
                .authorizationRequestResolver(authorizationRequestResolver(clientRegistrationRepository())) 
                .and()
	            .userInfoEndpoint()
	                .userService(customOAuth2UserService)
	            .and()
	            .successHandler(oAuth2SuccessHandler)
	        .and()
		        .logout()
		        .logoutUrl("/logout") // 로그아웃을 처리할 주소 (기본값 /logout)
		        .logoutSuccessUrl("/board/home");

        // JWT 필터를 시큐리티 필터 체인에 등록
        http.addFilterBefore(new JwtAuthenticationFilter(jwtTokenProvider, memberDao), 
                UsernamePasswordAuthenticationFilter.class);
    }
    
    //카카오로 로그인할때 자동으로 되는걸 방지하기 위해 주소창에 추가하는게 아니라 새로 함수 추가
    private OAuth2AuthorizationRequestResolver authorizationRequestResolver(
            ClientRegistrationRepository clientRegistrationRepository) {
        
        final DefaultOAuth2AuthorizationRequestResolver defaultResolver =
                new DefaultOAuth2AuthorizationRequestResolver(
                        clientRegistrationRepository, "/oauth2/authorization");

        return new OAuth2AuthorizationRequestResolver() {
            @Override
            public OAuth2AuthorizationRequest resolve(HttpServletRequest request) {
                OAuth2AuthorizationRequest authRequest = defaultResolver.resolve(request);
                // 여기서 request 정보를 같이 넘겨줍니다.
                return authRequest != null ? customRequest(request, authRequest) : null;
            }

            @Override
            public OAuth2AuthorizationRequest resolve(HttpServletRequest request, String clientRegistrationId) {
                OAuth2AuthorizationRequest authRequest = defaultResolver.resolve(request, clientRegistrationId);
                // 여기서도 request 정보를 같이 넘깁니다.
                return authRequest != null ? customRequest(request, authRequest) : null;
            }

            // customRequest가 request를 받도록 수정했습니다.
            private OAuth2AuthorizationRequest customRequest(HttpServletRequest request, OAuth2AuthorizationRequest authRequest) {
                
                // 주소창에 "/kakao" 가 포함되어 있는지 확인 (가장 확실한 방법!)
                if (!request.getRequestURI().contains("/kakao")) {
                    return authRequest;
                }

                // 카카오라면 기존 파라미터를 복사해서 prompt=login을 추가
                Map<String, Object> additionalParameters = new java.util.LinkedHashMap<String, Object>(authRequest.getAdditionalParameters());
                additionalParameters.put("prompt", "login");

                return OAuth2AuthorizationRequest.from(authRequest)
                        .additionalParameters(additionalParameters)
                        .build();
            }
        };
    }
    
}