package woo.edu.c.dao;

import java.util.List;

import woo.edu.c.vo.boardVo;
import woo.edu.c.vo.testVo;

public interface BoardDao {

	List<boardVo> boardVoList() throws Exception;
	
	void register(boardVo vo) throws Exception;
	
	boardVo read(Long boardNumber) throws Exception;
	
	void update(boardVo vo) throws Exception;
	
	void delete(Long boardNumber) throws Exception;
	
	void fakeDelete(Long boardNumber) throws Exception;
	
	void fakeDeleteList(List<Long> board) throws Exception;

}
