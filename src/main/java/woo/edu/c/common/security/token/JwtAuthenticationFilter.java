package woo.edu.c.common.security.token;

import java.io.IOException;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.GenericFilterBean;
import org.springframework.web.filter.OncePerRequestFilter;

import lombok.RequiredArgsConstructor;
import woo.edu.c.common.security.auth.oauth2User.PrincipalDetails;
import woo.edu.c.dao.MemberDao;
import woo.edu.c.vo.MemberVo;

@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter { 
	
	private final JwtTokenProvider jwtTokenProvider;
	
	private final MemberDao memberDao; // 유저 정보 조회를 위해 필요

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, 
                                    FilterChain filterChain) throws ServletException, IOException {
        
    	String token = parseBearerToken(request);

        // 2. [추가] 만약 헤더에 토큰이 없다면, URL 파라미터(?token=...)에서 찾아봅니다!
        // 구글 로그인 직후 리다이렉트될 때 이 코드가 작동해야 무한 루프를 탈출합니다.
        if (token == null) {
            token = request.getParameter("token");
            // 디버깅용 (서버 콘솔에 찍어보세요)
            if (token != null) System.out.println("URL 파라미터에서 토큰 발견!");
        }

        // 3. 토큰이 있다면 검증하고 인증 처리
        if (token != null && jwtTokenProvider.validateToken(token)) {
            String email = jwtTokenProvider.getEmailFromToken(token);
            MemberVo member = null;
			try {
				member = memberDao.getMemberByEmail(email);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

            if (member != null) {
                PrincipalDetails principal = new PrincipalDetails(member, null);
                Authentication auth = new UsernamePasswordAuthenticationToken(
                        principal, null, principal.getAuthorities());
                SecurityContextHolder.getContext().setAuthentication(auth);
                
                System.out.println("인증 성공: " + email);
            }
        }

        filterChain.doFilter(request, response);
    }
    
    private String parseBearerToken(HttpServletRequest request) {
        // 1. 먼저 HTTP 헤더에서 토큰을 찾아봅니다.
        String bearerToken = request.getHeader("Authorization");
        if (StringUtils.hasText(bearerToken) && bearerToken.startsWith("Bearer ")) {
            return bearerToken.substring(7);
        }

        // 2. [추가] 헤더에 없다면 URL 파라미터(?token=...)에서 찾아봅니다.
        // 구글 로그인 직후 리다이렉트될 때 이 코드가 작동합니다!
        String tokenParam = request.getParameter("token");
        if (StringUtils.hasText(tokenParam)) {
            return tokenParam;
        }

        return null;
    }
}