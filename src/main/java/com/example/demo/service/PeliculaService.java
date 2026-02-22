package com.example.demo.service;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Pelicula;

import com.example.demo.repository.PeliculaRepository;


@Service

public class PeliculaService {

	@Autowired
	private PeliculaRepository PeliculaRepository;

	public List<Pelicula> getPeliculaListAll() {
		
		return PeliculaRepository.findAll();
	}

	public Pelicula register(Pelicula pelicula) {
		
		return PeliculaRepository.save(pelicula);
	}


	public Pelicula update(Pelicula pelicula) {
		
		return PeliculaRepository.save(pelicula);
	}


	public void delete(Long id) {
		
		PeliculaRepository.deleteById(id);
	}

		
	public Pelicula getPeliculaById(Long id) {
		
		return PeliculaRepository.findById(id).orElse(null);
	}
		
	
	
	
}
