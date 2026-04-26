package woo.edu.c.controller;

import java.util.List;

import javax.inject.Inject;

import woo.edu.c.service.BoardService;
import woo.edu.c.vo.boardVo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class BoardAjaxController {
	
	@Inject
	private BoardService boardService; 
	
	@GetMapping("/board/boardAjax")
	public String boardListAjax() throws Exception {
		return	"/boardAjax/boardListAjax";		
	}
	
	
	@GetMapping("/board/api/boardList")
	@ResponseBody
	public List<boardVo> getBoardList() throws Exception{
		List<boardVo> list = boardService.boardList();
		return list;
	}
	
	@GetMapping("/board/api/viewBoard")
	@ResponseBody
	public boardVo viewBoard(@RequestParam("boardNumber") Long boardNumber) throws Exception{
		boardVo vo = boardService.read(boardNumber);
		return vo;
	}
	
	@GetMapping("/board/api/register")
	@ResponseBody
	public void viewRegister() throws Exception{
		
	}
	
	@PostMapping("/board/api/register")
	@ResponseBody
	public String register(@RequestBody boardVo vo) throws Exception{
		boardService.register(vo);
		return "success";
	}
	
	@PostMapping("/board/api/fakeDelete")
	@ResponseBody
	public String fakeDelete(@RequestParam("boardNumber") Long boardNumber) throws Exception{
		boardService.fakeDelete(boardNumber);
		return "success";
	}
	
	@PostMapping("/board/api/fakeDeleteList")
	@ResponseBody
	public String fakeDeleteList(@RequestBody List<Long> boardNumbers) throws Exception{
		boardService.fakeDeleteList(boardNumbers);;
		return "success";
	}
	
}
