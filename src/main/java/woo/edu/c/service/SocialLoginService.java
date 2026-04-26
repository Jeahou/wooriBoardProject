package woo.edu.c.service;

import woo.edu.c.vo.MemberVo;

public interface SocialLoginService {
	
	public MemberVo getLoginUserInfo(String code) throws Exception;
	
	public String getLoginCode();
	
}
