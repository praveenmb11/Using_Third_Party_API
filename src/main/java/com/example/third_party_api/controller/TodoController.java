package com.example.third_party_api.controller;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.example.third_party_api.model.Todo;
import com.example.third_party_api.service.TodoService;

@RestController
public class TodoController {

	
	  @Autowired 
	  TodoService todoService;
	 
	@GetMapping("/show")
	public void show() {
		RestTemplate restTemplate=new RestTemplate();
		Todo[] list=restTemplate.getForObject("https://jsonplaceholder.typicode.com/todos", Todo[].class );
		/* todoService.insert(list); */
		todoService.insert(Arrays.asList(list));
	}
}
