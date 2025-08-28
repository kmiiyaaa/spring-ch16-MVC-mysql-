package com.kmii.board.command;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.ui.Model;

import com.kmii.board.dao.BoardDao;
import com.kmii.board.dto.BoardDto;

public class BListCommand implements BCommand {
	
	
	public void execute(Model model,HttpServletRequest request) {
		
		BoardDao boardDao = new BoardDao();
		List<BoardDto> bDtos = boardDao.boardList();
		model.addAttribute("bDtos",bDtos);
		
		
	}

}
