package woo.edu.c.service;

import java.util.List;

import javax.annotation.Resource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import woo.edu.c.controller.HomeController;
import woo.edu.c.dao.BoardDao;
import woo.edu.c.vo.boardVo;
import woo.edu.c.vo.testVo;


@Service
public class BoardServiceImpl implements BoardService{
	private static final Logger logger = LoggerFactory.getLogger(HomeController.class);
	
	@Resource
	private BoardDao boardDao;
	
	@Override
	public List<boardVo> boardList() throws Exception {
		return  boardDao.boardVoList();
	}
	
	@Override
	public void register(boardVo vo) throws Exception {
		boardDao.register(vo);
	}
	
	@Override
	public boardVo read(Long boardNumber) throws Exception {
		return boardDao.read(boardNumber);
	}
	
	@Override
	public void update(boardVo vo) throws Exception{
		boardDao.update(vo);
	}
	
	@Override
	public void delete(Long boardNumber) throws Exception{
		boardDao.delete(boardNumber);
	}
	
	@Override
	public void fakeDelete(Long boardNumber) throws Exception{
		boardDao.fakeDelete(boardNumber);
	}

	@Override
	public void fakeDeleteList(List<Long> board) throws Exception{
		boardDao.fakeDeleteList(board);
	}
}
