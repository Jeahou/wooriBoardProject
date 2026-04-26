package woo.edu.c.controller;

import java.util.Map;

import woo.edu.c.common.security.token.JwtTokenProvider;
import woo.edu.c.service.MemberService;
import woo.edu.c.service.SocialLoginService;
import woo.edu.c.vo.MemberVo;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class JwtLoginController {
	
	private final Map<String, SocialLoginService> loginService;
	private final MemberService memberService;
	private final JwtTokenProvider jwtTokenProvider;
	
	/*
	 * @RequestMapping("/logout") public String logoutPage() { return
	 * "redirect:/board/home"; }
	 * 
	 * @RequestMapping("auth/{provider}/login") public String
	 * socialLogin(@PathVariable("provider") String provider) { SocialLoginService
	 * service = loginService.get((provider) + "LoginServiceImpl"); return
	 * "redirect:"+ service.getLoginCode(); }
	 */
	
	/*
	 * @RequestMapping("auth/{provider}/callback") public String
	 * googleCallback(@PathVariable("provider") String provider,
	 * 
	 * @RequestParam("code") String code) throws Exception {
	 * 
	 * // 1. 소셜 로그인 서비스로부터 유저 정보 획득 MemberVo memberInfo = loginService.get(provider
	 * + "LoginServiceImpl").getLoginUserInfo(code);
	 * 
	 * // 2. 우리 DB에 저장하거나 확인 (MemberVo 반환) MemberVo chkMemberInfo =
	 * memberService.processSocialLogin(memberInfo);
	 * 
	 * // 3. [핵심] JWT 토큰 발행 // 이메일과 권한(Role)을 재료로 토큰을 만듭니다. String token =
	 * jwtTokenProvider.createToken(chkMemberInfo.getEmail(),
	 * chkMemberInfo.getRole());
	 * 
	 * // 4. [중요] 세션(session.setAttribute) 대신 토큰을 주소창에 실어서 보냅니다. // 프론트엔드(JSP/JS)는 이
	 * 토큰을 받아서 로컬스토리지에 저장하게 됩니다. return "redirect:/board/home?token=" + token; }
	 */
}
