package com.kmii.board.controller;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import com.kmii.board.command.BCommand;
import com.kmii.board.command.BListCommand;
import com.kmii.board.command.ContentViewCommand;
import com.kmii.board.command.WriteCommand;
import com.kmii.board.dao.BoardDao;
import com.kmii.board.dto.BoardDto;

@Controller
public class BoardController {
	
	BCommand command = null;
	
	@RequestMapping(value="/write_form")  //글쓰기 양식을 출력하는 요청 처리
	public String write_form() {
		return "writeForm";
	}
	
	@RequestMapping(value="/write")  //유저가 쓴글 DB에 삽입하는 요청 처리
	public String write(HttpServletRequest request, Model model) {
		
//		BoardDao boardDao = new BoardDao();
//		boardDao.write(request.getParameter("bname"), request.getParameter("btitle"), request.getParameter("bcontent"));
		
		command = new WriteCommand();
		command.execute(model, request);
		
		return "redirect:boardList";  // 그냥 boardList만 적으면 데이터없는 jsp로이동, direct에 실어줘야한다
	}
	
	@RequestMapping(value="/boardList")  //유저가 쓴글 DB에 삽입하는 요청 처리
	public String boardList(HttpServletRequest request, Model model) {
//		BoardDao boardDao = new BoardDao();
//		List<BoardDto> bDtos = boardDao.boardList();
//		model.addAttribute("bDtos",bDtos);
		
		command = new BListCommand();
		command.execute(model, request);
		
		return "boardList";  // 그냥 boardList만 적으면 데이터없는 jsp로이동, direct에 실어줘야한다
		
	}
	
	@RequestMapping(value="/content_view")
	public String content_view(HttpServletRequest request, Model model, HttpServletResponse response) {
		
//		String bnum = request.getParameter("bnum"); //유저가 클릭한 글번호
//		BoardDao boardDao = new BoardDao();
//		BoardDto boardDto = boardDao.contentView(bnum);
//		
//		model.addAttribute("bDto", boardDto);
		
		command = new ContentViewCommand();
		command.execute(model, request);
		return "contentView";
		
	}
	

}
