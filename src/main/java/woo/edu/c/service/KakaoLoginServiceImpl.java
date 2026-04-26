package woo.edu.c.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import lombok.RequiredArgsConstructor;
import woo.edu.c.dao.MemberDao;
import woo.edu.c.vo.MemberVo;
import woo.edu.c.vo.Role;



@Service("kakaoLoginServiceImpl")
@RequiredArgsConstructor
public class KakaoLoginServiceImpl implements SocialLoginService{
	
	private final MemberDao memberDao;
	
	@Value("${kakao.client.id}")
	private String clientId;
	
	@Value("${kakao.redirect.uri}")
	private String redirectUri;

	@Override
	public MemberVo getLoginUserInfo(String code) throws Exception {
		// TODO Auto-generated method stub
		RestTemplate restTemplate = new RestTemplate();
        JsonParser parser = new JsonParser();

        // 1. 토큰 요청
        MultiValueMap<String, String> params = new LinkedMultiValueMap<>();
        params.add("grant_type", "authorization_code");
        params.add("client_id", clientId);
        params.add("redirect_uri", redirectUri);
        params.add("code", code);

        ResponseEntity<String> response = restTemplate.postForEntity("https://kauth.kakao.com/oauth/token", params, String.class);
        JsonObject jsonObj = parser.parse(response.getBody()).getAsJsonObject();
        String accessToken = jsonObj.get("access_token").getAsString();

        // 2. 유저 정보 요청 (헤더에 Bearer 토큰 담기)
        HttpHeaders headers = new HttpHeaders();
        headers.add("Authorization", "Bearer " + accessToken);
        headers.add("Content-type", "application/x-www-form-urlencoded;charset=utf-8");
        
        HttpEntity<String> request = new HttpEntity<>(headers);
        ResponseEntity<String> userResourceResponse = restTemplate.exchange(
                "https://kapi.kakao.com/v2/user/me", 
                HttpMethod.GET, request, String.class);

        // 3. 카카오 JSON 파싱 (구조가 중첩되어 있음 주의!)
        JsonObject userJson = parser.parse(userResourceResponse.getBody()).getAsJsonObject();
        
        // 카카오는 유저 정보가 kakao_account라는 객체 안에 이메일이 들어있습니다.
        JsonObject kakaoAccount = userJson.get("kakao_account").getAsJsonObject();
        JsonObject profile = kakaoAccount.get("profile").getAsJsonObject();

        String email = kakaoAccount.get("email").getAsString();
        String name = profile.get("nickname").getAsString();
        String kakaoId = userJson.get("id").getAsString();

        return MemberVo.builder()
                .email(email)
                .name(name)
                .snsId(kakaoId)
                .snsType("KAKAO")
                .role(Role.USER)
                .build();
    }
	

	@Override
	public String getLoginCode() {
		// TODO Auto-generated method stub
		return UriComponentsBuilder.fromHttpUrl("https://kauth.kakao.com/oauth/authorize")
                .queryParam("client_id", clientId)
                .queryParam("redirect_uri", redirectUri)
                .queryParam("response_type", "code")
                .toUriString();
	}
	
}
