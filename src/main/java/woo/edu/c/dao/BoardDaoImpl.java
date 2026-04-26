package woo.edu.c.dao;

import java.util.List;

import javax.inject.Inject;

import org.apache.ibatis.session.SqlSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import woo.edu.c.controller.HomeController;
import woo.edu.c.vo.boardVo;

@Repository
public class BoardDaoImpl implements BoardDao {
	private static final Logger logger = LoggerFactory.getLogger(HomeController.class);
	// mybatis
	@Inject
	private SqlSession sql;
	
	private static String namespace = "boardMapper";

	@Override
	public List<boardVo> boardVoList() {
		return sql.selectList(namespace + ".board");
	}
	
	@Override
	public void register(boardVo vo) {
		sql.insert(namespace + ".insertBoard", vo);
	}
	
	@Override
	public boardVo read(Long boardNumber) {
		return sql.selectOne(namespace + ".selectBoard", boardNumber);
	}
	
	@Override
	public void update(boardVo vo) {
		sql.update(namespace + ".updateBoard", vo);
	}
	
	@Override
	public void delete(Long boardNumber) {
		sql.delete(namespace + ".deleteBoard", boardNumber); 
	}
	
	@Override
	public void fakeDelete(Long boardNumber) {
		sql.update(namespace + ".fakeDeleteBoard", boardNumber); 
	}
	
	@Override
	public void fakeDeleteList(List<Long> board) {
		sql.update(namespace + ".fakeDeleteBoards", board);
	}
}
