package com.example.third_party_api.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.third_party_api.model.Todo;
import com.example.third_party_api.repository.TodoRepository;

@Service
public class TodoService {
	/*
	 * @Autowired Todo todo;
	 */
	@Autowired
	TodoRepository todoRepository;

	/*
	 * public void insert(Todo[] list) { ArrayList<Todo> arrayList=new
	 * ArrayList<Todo>(); for(Todo a:list) { Todo todo=new Todo();
	 * todo.setId(a.getId()); todo.setTitle(a.getTitle());
	 * todo.setCompleted(a.isCompleted()); todoRepository.save(todo);
	 * arrayList.add(todo); } todoRepository.saveAll(arrayList); }
	 */
	public void insert(List<Todo> todos) {
		todoRepository.saveAll(todos);
	}
}
