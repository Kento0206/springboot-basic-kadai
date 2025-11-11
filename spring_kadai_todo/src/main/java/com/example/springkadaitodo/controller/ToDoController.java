package com.example.springkadaitodo.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.springkadaitodo.entity.ToDo;
import com.example.springkadaitodo.service.ToDoService;


@Controller
public class ToDoController {
	private final ToDoService service;
	
	public ToDoController(ToDoService service) {
		this.service = service;
	}
	
	@GetMapping("todo")
	public String showTodoList(Model model) {
		List<ToDo> list = service.getAllList();
		
		model.addAttribute("list",list);
		
		return "todoView";
	}
	
}
