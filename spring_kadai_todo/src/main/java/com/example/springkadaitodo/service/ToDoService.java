package com.example.springkadaitodo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.springkadaitodo.Repository.ToDoRepository;
import com.example.springkadaitodo.entity.ToDo;

@Service
public class ToDoService {
	private final ToDoRepository repository;
	
	public ToDoService(ToDoRepository repository) {
		this.repository = repository;
	}
	
	public List<ToDo> getAllList(){
		return repository.findAll();
	}
}
