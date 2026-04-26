package woo.edu.c.common.security.auth.oauth2User;

import java.util.Map;

import lombok.Getter;

public class KakaoUserInfo implements OAuth2UserInfo {
	
	private Map<String, Object> attribute;	
	
	public KakaoUserInfo(Map<String, Object> attribute) {
		this.attribute = attribute;
	}
	
	@Override
	public String getProviderId() {
		// TODO Auto-generated method stub
		return String.valueOf(attribute.get("id"));
	}

	@Override
	public String getProvider() {
		// TODO Auto-generated method stub
		return "KAKAO";
	}

	@Override
	public String getEmail() {
		// TODO Auto-generated method stub
		Map<String, Object> kakaoAccount = (Map<String, Object>) attribute.get("kakao_account");
		return (String) kakaoAccount.get("email");
	}

	@Override
	public String getName() {
		// TODO Auto-generated method stub
		Map<String, Object> kakaoAccount = (Map<String, Object>) attribute.get("kakao_account");
		Map<String, Object> profile = (Map<String, Object>) kakaoAccount.get("profile");
		return (String) profile.get("nickname");
	}

}
