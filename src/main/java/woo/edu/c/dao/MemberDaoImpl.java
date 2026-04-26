package woo.edu.c.dao;

import javax.inject.Inject;

import org.apache.ibatis.session.SqlSession;
import org.springframework.stereotype.Repository;

import woo.edu.c.vo.MemberVo;

@Repository
public class MemberDaoImpl implements MemberDao{
	
	@Inject
	private SqlSession sql;
	
	private static String namespace = "memberMapper";
	
	@Override
	public void register(MemberVo vo) throws Exception {
		// TODO Auto-generated method stub
		sql.insert(namespace + ".insertMember", vo);
	}
	
	@Override
	public void registerLocal(MemberVo vo) throws Exception {
		// TODO Auto-generated method stub
		sql.insert(namespace + ".registerNomalMember", vo);
	}

	@Override
	public MemberVo getMemberByEmail(String email) throws Exception {
		// TODO Auto-generated method stub
		return sql.selectOne(namespace + ".selectMemberByEmail", email);
	}

}
