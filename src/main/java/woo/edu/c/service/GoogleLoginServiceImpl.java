package woo.edu.c.service;

import javax.annotation.Resource;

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

import woo.edu.c.dao.MemberDao;
import woo.edu.c.vo.MemberVo;
import woo.edu.c.vo.Role;

@Service
public class GoogleLoginServiceImpl implements SocialLoginService {

	@Resource
	private MemberDao memberDao;

	@Value("${google.client.id}")
	private String clientId;

	@Value("${google.client.secret}")
	private String clientPassword;

	@Value("${google.redirect.uri}")
	private String redirectUri;
	
	private RestTemplate restTemplate;
	private HttpHeaders headers;
	
	  //코드 받아오기 인증
	  
	  @Override 
	  public String getLoginCode() { 
		  // TODO Auto-generated method stub
		  return UriComponentsBuilder.fromHttpUrl("https://accounts.google.com/o/oauth2/v2/auth") 
				  .queryParam("client_id",clientId) 
				  .queryParam("redirect_uri", redirectUri)
				  .queryParam("response_type", "code") 
				  .queryParam("scope", "email profile")
				  .toUriString(); 
		 }

	
	  // 받아온 코드로 비밀번호와 함께 다시 유저정보 받아오기
	  
	  @Override 
	  public MemberVo getLoginUserInfo(String code) throws Exception { 
		  //TODO Auto-generated method stub 
		  // 1. 코드를 이용해 구글에 Access Token 요청 (POST 방식)
		  // 2. 받은 토큰으로 유저 정보(email, name) 요청
	  
		  MultiValueMap<String, String> params = new LinkedMultiValueMap<String,String>(); 
		  params.add("code", code); params.add("client_id", clientId);
		  params.add("client_secret", clientPassword); 
		  // @Value로 가져온 비밀번호
		  params.add("redirect_uri", redirectUri); 
		  params.add("grant_type","authorization_code");
		  
		  // 2. 구글 서버에 POST 요청 보내기 RestTemplate restTemplate = new RestTemplate();
		  ResponseEntity<String> response = restTemplate.postForEntity("https://oauth2.googleapis.com/token", params, String.class );
		  
		  JsonParser parser = new JsonParser(); 
		  JsonObject jsonObj = parser.parse(response.getBody()).getAsJsonObject(); 
		  String accessToken = jsonObj.get("access_token").getAsString();
		  
		  // 2. 받은 access_token으로 유저 정보 요청 HttpHeaders headers = new HttpHeaders();
		  headers.add("Authorization", "Bearer " + accessToken); 
		  HttpEntity<String> request = new HttpEntity<String>(headers);
		  
		  ResponseEntity<String> userResourceResponse = restTemplate.exchange("https://www.googleapis.com/oauth2/v2/userinfo", 
				  																HttpMethod.GET, request, String.class );
		  
		  JsonObject userJson = parser.parse(userResourceResponse.getBody()).getAsJsonObject(); 
		  String email = userJson.get("email").getAsString();
		  String name = userJson.get("name").getAsString(); 
		  String googleId = userJson.get("id").getAsString();
		  
		  return MemberVo.builder() 
				  .email(email) 
				  .name(name) 
				  .snsId(googleId)
				  .snsType("GOOGLE") 
				  .role(Role.USER) 
				  .build();
		  
		  }
	 
}
