package com.kmii.board.command;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.ui.Model;

import com.kmii.board.dao.BoardDao;
import com.kmii.board.dto.BoardDto;

public class ContentViewCommand implements BCommand {

	@Override
	public void execute(Model model, HttpServletRequest request) {
		// TODO Auto-generated method stub
		
		String bnum = request.getParameter("bnum"); //유저가 클릭한 글번호
		BoardDao boardDao = new BoardDao();
		BoardDto bDto = boardDao.contentView(bnum);
		
		model.addAttribute("bDto", bDto);

	}

}
