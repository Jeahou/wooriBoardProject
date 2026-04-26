package woo.edu.c.common.security.auth;

import java.util.Map;

import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserService;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.OAuth2Error;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import woo.edu.c.common.security.auth.oauth2User.GoogleUserInfo;
import woo.edu.c.common.security.auth.oauth2User.KakaoUserInfo;
import woo.edu.c.common.security.auth.oauth2User.OAuth2UserInfo;
import woo.edu.c.common.security.auth.oauth2User.PrincipalDetails;
import woo.edu.c.dao.MemberDao;
import woo.edu.c.service.MemberService;
import woo.edu.c.vo.MemberVo;
import woo.edu.c.vo.Role;

@Service
@RequiredArgsConstructor
public class CustomOAuth2UserService implements OAuth2UserService<OAuth2UserRequest, OAuth2User>{
	
	// DAO가 아닌 MemberService를 호출하여 비즈니스 로직과 DB 처리 분리
    private final MemberService memberService;

    @Override
	public OAuth2User loadUser(OAuth2UserRequest userRequest) throws OAuth2AuthenticationException {
		// TODO Auto-generated method stub
    	
    	// 1. 구글(또는 타 소셜)에서 유저 정보 가져오기
        OAuth2UserService<OAuth2UserRequest, OAuth2User> delegate = new DefaultOAuth2UserService();
        OAuth2User oAuth2User = delegate.loadUser(userRequest);

        // 2. 어떤 소셜 로그인인지 식별 (예: "google", "naver")
        String registrationId = userRequest.getClientRegistration().getRegistrationId();
        
        // 3. 소셜별로 다른 JSON 구조를 우리가 만든 DTO(OAuth2UserInfo)로 통일
        OAuth2UserInfo userInfo = null;
        if ("google".equals(registrationId)) {
            userInfo = new GoogleUserInfo(oAuth2User.getAttributes());
        }else if ("kakao".equals(registrationId)) {
        	userInfo = new KakaoUserInfo(oAuth2User.getAttributes());
        } 
        //else if ("naver".equals(registrationId)) { ... } 
        

        // 4. 추출한 정보로 MemberVo 생성 (Setter 없이 Builder만 사용!)
        MemberVo rawMember = MemberVo.builder()
                .email(userInfo.getEmail())
                .name(userInfo.getName())
                .snsId(userInfo.getProviderId())
                .snsType(userInfo.getProvider())
                .role(Role.USER) // Enum 사용 (MemberVo의 Role 타입에 맞게 세팅)
                .build();

        // 5. DB 저장 및 업데이트 (MemberService가 알아서 처리)
        MemberVo processedMember;
        try {
            processedMember = memberService.processSocialLogin(rawMember);
        } catch (Exception e) {
            // DB 처리 중 예외 발생 시 시큐리티 예외로 변환하여 던짐
            throw new OAuth2AuthenticationException(null, "소셜 로그인 DB 처리 중 오류 발생", e);
        }

        // 6. 스프링 시큐리티 전용 포장지(PrincipalDetails)에 담아서 리턴
        // 이때 oAuth2User.getAttributes() 원본 데이터도 같이 넘겨줍니다.
        return new PrincipalDetails(processedMember, oAuth2User.getAttributes());
	}
	
	
}