package woo.edu.c.service;

import java.util.List;

import woo.edu.c.vo.boardVo;

public interface BoardService {
	
	public List<boardVo> boardList() throws Exception;
	
	public void register(boardVo vo) throws Exception;
	
	public boardVo read(Long boardNumber) throws Exception;
	
	public void update(boardVo vo) throws Exception;
	
	public void delete(Long boardNumber) throws Exception;
	
	public void fakeDelete(Long boardNumber) throws Exception;
	
	public void fakeDeleteList(List<Long> board) throws Exception;

}
