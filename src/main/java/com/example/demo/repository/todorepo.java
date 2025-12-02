package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.model.Todo;



@Repository
public interface todorepo extends JpaRepository<Todo, Long>{
	
}
