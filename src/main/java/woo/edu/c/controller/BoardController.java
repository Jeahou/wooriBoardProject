package woo.edu.c.controller;

import java.util.List;


import javax.inject.Inject;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import woo.edu.c.dao.BoardDao;
import woo.edu.c.service.BoardService;
import woo.edu.c.vo.boardVo;
import woo.edu.c.vo.testVo;

@Controller
public class BoardController {
	
	private static final Logger logger = LoggerFactory.getLogger(HomeController.class);
	
	@Inject
	private BoardService boardService;
	
	@RequestMapping(value = "/board/home")
	public String home(Model model, HttpServletRequest req, HttpServletResponse res) throws Exception {
		logger.info("/mainBoard");
		return "board/mainBoard";
	}
	
	//리스트를 보여주는 get 컨트롤러
	@RequestMapping(value = "/board/boardList", method = RequestMethod.GET)
	public String boardListTest(Model model, HttpServletRequest req, HttpServletResponse res) throws Exception{
		logger.info("/boardList");
		List<boardVo> list = boardService.boardList();
		model.addAttribute("list", list);
		return "board/boardList";
	}
	
	//글쓰기 눌렀을시 화면 보여주는 get 컨트롤러
	@RequestMapping(value = "/board/register", method = RequestMethod.GET)
	public String registerForm() throws Exception{
		logger.info("/registerForm");
		return "board/register";
	}
	
	//setter사용 없이 파라메타를 받아서 빌더로 객체 생성 (dto사용 안할시)
	//글 등록 버튼 누를시 post 실행 컨트롤러
	@RequestMapping(value = "/board/register", method = RequestMethod.POST)
	public String registerAction(@RequestParam("title") String title, 
			@RequestParam("content") String content,
			@RequestParam("author") String author) throws Exception{
		logger.info("/registerAction" + title);
		
		boardVo vo = boardVo.builder()
				.author(author)
				.title(title)
				.content(content).build();
		boardService.register(vo);
		return "redirect:/board/boardList";
	}
	
	//글 선택했을시 글 번호로 보여주는 get 컨트롤러
	@RequestMapping(value = "/board/viewBoard", method = RequestMethod.GET)
	public String viewForm(@RequestParam("boardNumber") Long boardNumber,
						Model model, HttpServletRequest req, HttpServletResponse res) throws Exception{
		logger.info(String.valueOf(boardNumber));
		boardVo read = boardService.read(boardNumber);
		model.addAttribute("read", read);
		return "board/viewBoard";
	}
	
	//글 수정버튼 누를시 나오는 화면 보여주기 get 컨트롤러
	@RequestMapping(value = "/board/updateBoard", method = RequestMethod.GET)
	public String updateForm(@RequestParam("boardNumber") Long boardNumber,
			Model model, HttpServletRequest req, HttpServletResponse res) throws Exception{
			logger.info(String.valueOf(boardNumber));
			boardVo read = boardService.read(boardNumber);
			model.addAttribute("read", read);
			return "board/updateBoard";
	}
	
	//고유값이 변화 위험때문에 number 파라매타까지 받아와서 vo 생성 update 컨트롤러
	@RequestMapping(value = "/board/updateBoard", method = RequestMethod.POST)
	public String updateAction(@RequestParam("title") String title, 
			@RequestParam("content") String content,
			@RequestParam("author") String author,
			@RequestParam("boardNumber") Long boardNumber) throws Exception{
			logger.info(String.valueOf(boardNumber));
			
			boardVo vo = boardVo.builder()
					.boardNumber(boardNumber)
					.author(author)
					.title(title)
					.content(content).build();
			logger.info(String.valueOf(vo.getBoardNumber()));
			boardService.update(vo);
			return "redirect:/board/boardList";
	}
	
	//진짜 삭제 post 컨트롤러
	@RequestMapping(value = "/board/deleteBoard", method = RequestMethod.POST)
	public String deleteAction(@RequestParam("boardNumber") Long boardNumber) throws Exception  {
		boardService.delete(boardNumber);
		return "redirect:/board/boardList";
	}
	
	//update식으로 delete한것처럼 보이는 post 컨트롤러
	@RequestMapping(value = "/board/fakeDeleteBoard", method = RequestMethod.POST)
	public String fakeDeleteAction(@RequestParam("boardNumber") Long boardNumber) throws Exception  {
		boardService.fakeDelete(boardNumber);
		return "redirect:/board/boardList";
	}
		
		
}




