package com.example.demo.service;


import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.demo.model.Todo;
import com.example.demo.repository.todorepo;



@Service
public class todoservice {
	private final todorepo repo;
	
	public todoservice(todorepo repo) {
		this.repo = repo;
	}
	
	public Todo create(Todo todo) {
		return repo.save(todo);
	}
	
	public List<Todo> Findall(){
		return repo.findAll();
	}
	
	public Optional<Todo> getbyid(Long id) {
		return repo.findById(id);
	}
	
	public Todo update(Long id, Todo updated) {
		Todo existing = repo.findById(id).orElse(null);
		if(existing == null) {
			return null;
		}
		existing.setTitle(updated.getTitle());
		existing.setCompleted(updated.isCompleted());
		
		return repo.save(existing);
	}
	
	public boolean deletebyid(Long id) {
		Todo existing = repo.findById(id).orElse(null);
		
		if(existing == null) {
			return false;
		}
		
		repo.delete(existing);
		return true;
	}
}
