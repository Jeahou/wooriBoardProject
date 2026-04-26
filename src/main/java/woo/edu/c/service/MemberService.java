package woo.edu.c.service;

import woo.edu.c.vo.MemberVo;

public interface MemberService {
	
	public MemberVo processSocialLogin(MemberVo user) throws Exception;
	
	public MemberVo findMemberById(String email) throws Exception; 
	
	public void registerLocal(String email, String password, String name) throws Exception;
	
	public boolean checkId(String email) throws Exception;

}
