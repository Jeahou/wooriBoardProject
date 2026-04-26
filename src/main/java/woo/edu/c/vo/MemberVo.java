package woo.edu.c.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MemberVo {
	
	private Long memNumber;
	
	private String email;
	
	private String password;
	
	private String name;
	
	private String snsId;
	
	private String snsType;
	
	private Role role;
	
	private String regDate;
}
