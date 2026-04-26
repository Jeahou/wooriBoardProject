package woo.edu.c.controller;

import java.util.HashMap;
import java.util.Map;

import javax.inject.Inject;
import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.client.RestTemplate;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import lombok.RequiredArgsConstructor;
import woo.edu.c.common.security.auth.oauth2User.PrincipalDetails;
import woo.edu.c.common.security.token.JwtTokenProvider;
import woo.edu.c.service.MemberService;
import woo.edu.c.service.SocialLoginService;
import woo.edu.c.vo.MemberVo;


@Controller
@RequiredArgsConstructor
public class LoginController {
		
		private final MemberService memberService;
		private final JwtTokenProvider jwtTokenProvider;
		private final BCryptPasswordEncoder encoder;
		
		
		// 토큰이 있어야만 접근 가능한 보호된 구역
		@GetMapping("/api/user/info")
		@ResponseBody
		public Map<String, Object> getUserInfo(Authentication authentication) {
		    Map<String, Object> result = new HashMap<String, Object>();
		    
		    // 필터를 통과했다면 authentication에 PrincipalDetails가 들어있음
		    PrincipalDetails principal = (PrincipalDetails) authentication.getPrincipal();
		    MemberVo member = principal.getMemberVo();

		    // JS에서 사용할 키값들을 정의 (이 이름들이 중요합니다!)
		    result.put("email", member.getEmail());
		    result.put("name", member.getName());
		    result.put("snsType", member.getSnsType());
		    
		    return result; // Jackson 라이브러리가 {"email": "...", "name": "..."} 형태로 변환함
		}
		
		@PostMapping("/api/auth/login")
		@ResponseBody
		public ResponseEntity<?> login(@RequestBody Map<String, String> loginData) throws Exception {
			
			String userId = loginData.get("email");
	        String userPw = loginData.get("password");
	        
	        // 1. 아이디로 유저 조회 (기존 MemberDao 활용)
	        MemberVo member = memberService.findMemberById(userId);
	        	        
	        System.out.println("새 암호화 값: " + encoder.encode("1234"));

	        // 2. 유저가 존재하고 비밀번호가 일치하는지 확인
	        if (member != null && encoder.matches(userPw, member.getPassword())) {
	            // 3. 로그인 성공! JWT 토큰 생성 (구글 로그인과 동일한 로직)
	            String token = jwtTokenProvider.generateToken(member.getEmail(), member.getRole().name());

	            Map<String, Object> response = new HashMap<String, Object>();
	            response.put("accessToken", token);
	            response.put("message", "로그인 성공");
	            
	            return ResponseEntity.ok(response);
	        }
			
	        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("아이디 또는 비밀번호가 틀렸습니다.");
		
		}
		
		@PostMapping("/api/auth/registerLocal")
		@ResponseBody
		public ResponseEntity<?> registerLocal(@RequestBody MemberVo vo) throws Exception {
		
			try {
		        // 이미 vo 안에 email, password, name이 쏙쏙 들어가 있습니다.
		        memberService.registerLocal(vo.getEmail(), vo.getPassword(), vo.getName());

		        return ResponseEntity.ok("회원가입이 완료되었습니다.");
		    } catch (RuntimeException e) {
		        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
		    } catch (Exception e) {
		        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("서버 오류");
		    }
		}
		
		@GetMapping("/api/auth/check-email")
		public ResponseEntity<Boolean> checkEmail(@RequestParam String email) throws Exception {
		    // 유저가 있으면 true, 없으면 false 반환
		    boolean isDuplicate = memberService.checkId(email);
		    return ResponseEntity.ok(isDuplicate);
		}
		
}
