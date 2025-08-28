package com.kmii.board.command;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.ui.Model;

public interface BCommand {
	
	public void  execute(Model model, HttpServletRequest request);

}
