package woo.edu.c.common.security.token;

import java.util.Base64;
import java.util.Date;

import javax.annotation.PostConstruct;

import io.jsonwebtoken.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;


@Component
public class JwtTokenProvider {
	
	private String secretKey = "mysnsloginkey12345678901234567890";
	private long tokenValidTime = 30 * 60 * 1000L;
	
	
	// 객체 초기화, secretKey를 base64로 인코딩
	@PostConstruct //객체 생성 후 딱 한번만 실행됨
	protected void init() {
		secretKey = Base64.getEncoder().encodeToString(secretKey.getBytes());
	}
	
	//1. jwt 토큰생성
	public String generateToken(String email, String role) {
        Claims claims = Jwts.claims().setSubject(email);
        claims.put("role", role);

        Date now = new Date();
        return Jwts.builder()
                .setClaims(claims)
                .setIssuedAt(now)
                .setExpiration(new Date(now.getTime() + tokenValidTime))
                .signWith(SignatureAlgorithm.HS512, secretKey)
                .compact();
    }
	
	// [확인하기 1] 토큰이 유효한지 검증 (만료 여부, 변조 여부 등)
	public boolean validateToken(String token) {
        try {
            Jwts.parser().setSigningKey(secretKey).parseClaimsJws(token);
            return true;
        } catch (SignatureException e) {
            // 서명이 다를 때
            System.out.println("잘못된 JWT 서명입니다.");
        } catch (MalformedJwtException e) {
            // 토큰 형식이 잘못되었을 때
            System.out.println("잘못된 JWT 토큰입니다.");
        } catch (ExpiredJwtException e) {
            // 유효시간 만료
            System.out.println("만료된 JWT 토큰입니다.");
        } catch (Exception e) {
            // 기타 오류
            System.out.println("지원되지 않는 JWT 토큰입니다.");
        }
        return false;
    }
    
    // [확인하기 2] 토큰에서 유저 이메일 추출
    public String getEmailFromToken(String token) {
        return Jwts.parser()
                .setSigningKey(secretKey)
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }
	
  
    
}
