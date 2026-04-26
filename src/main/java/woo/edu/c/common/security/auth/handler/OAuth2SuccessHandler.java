package woo.edu.c.common.security.auth.handler;

import java.io.IOException;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationSuccessHandler;
import org.springframework.stereotype.Component;
import org.springframework.web.util.UriComponentsBuilder;

import lombok.RequiredArgsConstructor;
import woo.edu.c.common.security.auth.oauth2User.PrincipalDetails;
import woo.edu.c.common.security.token.JwtTokenProvider;
import woo.edu.c.service.MemberService;
import woo.edu.c.vo.MemberVo;
import woo.edu.c.vo.Role;

@Component
@RequiredArgsConstructor
public class OAuth2SuccessHandler extends SimpleUrlAuthenticationSuccessHandler{
	
	private final JwtTokenProvider jwtTokenProvider;

	@Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, 
                                        Authentication authentication) throws IOException {
        
        PrincipalDetails principal = (PrincipalDetails) authentication.getPrincipal();
        MemberVo member = principal.getMemberVo();

        // 1. 토큰 생성 (이메일과 권한 정보를 넣음)
        String token = jwtTokenProvider.generateToken(member.getEmail(), member.getRole().name());

        // 2. 프론트엔드로 전달 (예: 리다이렉트 주소 뒤에 붙여줌)
        String targetUrl = UriComponentsBuilder.fromUriString("/board/home") // 메인 페이지 경로
                .queryParam("token", token)
                .build().toUriString();
        getRedirectStrategy().sendRedirect(request, response, targetUrl);
    }
}
