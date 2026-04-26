package woo.edu.c.dao;

import org.springframework.stereotype.Repository;

import woo.edu.c.vo.MemberVo;


public interface MemberDao {
	
	public void register(MemberVo vo) throws Exception;
	
	public void registerLocal(MemberVo vo) throws Exception;
	
	public MemberVo getMemberByEmail(String email) throws Exception;
	

}
