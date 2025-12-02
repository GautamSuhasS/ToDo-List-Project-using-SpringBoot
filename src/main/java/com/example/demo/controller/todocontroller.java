package com.example.demo.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Todo;
import com.example.demo.service.todoservice;

@RestController 
@RequestMapping("/todos")
public class todocontroller {
	private final todoservice service;
	
	public todocontroller(todoservice service) {
		this.service = service;
	}
	
	@PostMapping
	public Todo create(@RequestBody Todo todo) {
		return service.create(todo);
	}
	
	@GetMapping 
	public List<Todo> getall(){
		return service.Findall();
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Todo> findtodo(@PathVariable Long id) {
		Optional<Todo> todo = service.getbyid(id);
		
		if(todo == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		else {
			return new ResponseEntity<>(todo.get(),HttpStatus.OK);
		}
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Todo> updatetodo(@PathVariable Long id,@RequestBody Todo todo){
		Todo updated = service.update(id,todo);		
		if(updated == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		else {
			return new ResponseEntity<>(updated,HttpStatus.OK);
		}
	}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        boolean deleted = service.deletebyid(id);

        if (deleted) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT); 
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
