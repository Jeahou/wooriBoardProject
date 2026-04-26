package woo.edu.c.controller;

import java.util.HashMap;
import java.util.Map;

import javax.inject.Inject;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import woo.edu.c.common.security.auth.oauth2User.PrincipalDetails;
import woo.edu.c.service.KakaoLoginServiceImpl;
import woo.edu.c.service.SocialLoginService;
import woo.edu.c.vo.MemberVo;

@Controller
public class TestController {
	
	private static final Logger logger = LoggerFactory.getLogger(HomeController.class);
	
	@Inject
	@Qualifier("kakaoLoginServiceImpl")
	private SocialLoginService kakaoService;
	
	// test
	@RequestMapping(value = "/board/test", method = RequestMethod.GET)
	public String test(Model model) throws Exception {
		logger.info("/board/test");
		return "/test/test";
	}
	
	@GetMapping("/api/auth/kakao/callback")
	@ResponseBody // 일단 데이터가 잘 오는지 확인하기 위해 붙입니다.
	public String kakaoCallback(@RequestParam String code) throws Exception {
		MemberVo user = kakaoService.getLoginUserInfo(code);
	    // 1. 카카오가 보내준 일회용 비밀번호(인가 코드)가 잘 찍히는지 확인!
	    System.out.println("카카오 인가 코드 수신 완료: " + code);
	    
	    // 2. 이 코드는 딱 1분만 유효합니다. 
	    // 이제 이 코드를 들고 카카오 서버로 가서 '진짜 신분증(AccessToken)'을 받아와야 합니다.
	    
	    return "유저 이메일" + user.getEmail();
	}
	
	@GetMapping("/auth/kakao/login")
	public String kakaoLogin() {
	    // kakaoService에서 미리 만들어둔 구글/카카오 로그인 URL을 가져옵니다.
	    String kakaoAuthUrl = kakaoService.getLoginCode();
	    
	    System.out.println("카카오 로그인 창으로 이동: " + kakaoAuthUrl);
	    
	    // 카카오가 제공하는 로그인 화면으로 브라우저를 보냅니다!
	    return "redirect:" + kakaoAuthUrl;
	}
}
