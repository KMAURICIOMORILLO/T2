package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Cursos2;

import com.example.demo.repository.Cursos2Repository;


@Service

public class Cursos2Service {

	@Autowired
	private Cursos2Repository Cursos2Repository;

	public List<Cursos2> getCursos2ListAll() {
		
		return Cursos2Repository.findAll();
	}

	public Cursos2 register(Cursos2 cursos) {
		
		return Cursos2Repository.save(cursos);
	}


	public Cursos2 update(Cursos2 cursos) {
		
		return Cursos2Repository.save(cursos);
	}


	public void delete(Long id) {
		
		Cursos2Repository.deleteById(id);
	}

		
	public Cursos2 getCursos2ById(Long id) {
		
		return Cursos2Repository.findById(id).orElse(null);
	}
		
	
	
	
}
