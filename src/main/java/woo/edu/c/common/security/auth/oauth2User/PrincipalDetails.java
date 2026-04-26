package woo.edu.c.common.security.auth.oauth2User;

import java.util.Collection;
import java.util.Collections;
import java.util.Map;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.core.user.OAuth2User;

import lombok.AllArgsConstructor;
import lombok.Getter;
import woo.edu.c.vo.MemberVo;


@Getter
@AllArgsConstructor
public class PrincipalDetails implements OAuth2User{
	
	private MemberVo memberVo;
	private Map<String, Object> attributes;
	
	public MemberVo getMemberVo() {
        return memberVo;
    }

	@Override
    public Map<String, Object> getAttributes() {
        return attributes;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        // 유저의 권한 리턴 (일단 임시로 ROLE_USER 고정)
    	String roleName = "ROLE_" + memberVo.getRole().name();
        return Collections.singletonList(new SimpleGrantedAuthority(roleName));
    }

    @Override
    public String getName() {
        // 구글의 고유 PK인 sub 값 리턴
        return memberVo.getSnsId(); 
    }

}
