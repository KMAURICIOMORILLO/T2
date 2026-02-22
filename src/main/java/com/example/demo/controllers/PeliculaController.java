package com.example.demo.controllers;


import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.model.Pelicula;
import com.example.demo.service.PeliculaService;

@Controller
@RequestMapping("/pelicula")
public class PeliculaController {

	
	@Autowired
	private PeliculaService PeliculaService;
	
	@GetMapping("/list")
	public String list (Model model) {
		
		List<Pelicula> listPeliculas =  PeliculaService.getPeliculaListAll();
			
		model.addAttribute("peliculas",listPeliculas);
	
		return "PeliculasListar";
	}
	
	
	
	@GetMapping("/register")	
	public String register() {
		return "PeliculasRegistrar";
	}
	
	
	@PostMapping("/register")
	public String registerPelicula(@RequestParam("nombrePelicula")String nombre,
									@RequestParam("directorPelicula")String director, 
									@RequestParam("fechaestrenoPelicula")LocalDate fechaestreno, Model model) {
		Pelicula pelicula = new Pelicula();
		pelicula.setNombre(nombre);
		pelicula.setDirector(director);
		pelicula.setFechaestreno(fechaestreno);
		PeliculaService.register(pelicula);
		List<Pelicula> listPeliculas= PeliculaService.getPeliculaListAll();
		model.addAttribute("peliculas",listPeliculas);
		return "PeliculasListar";
	}
	
	
	@GetMapping("/edit/{id}")	
	public String getPelicula(@PathVariable Long id, Model model) {
		Pelicula pelicula= PeliculaService.getPeliculaById(id);
		model.addAttribute("pelicula",pelicula);
		return "PeliculasEditar";
	}
	
	
	
@PostMapping("/edit")
public String updatePeliculas(@RequestParam("id") Long id, 
		@RequestParam("nombrePelicula")String nombre,
		@RequestParam("directorPelicula")String director, 
		@RequestParam("fechaestrenoPelicula")LocalDate fechaestreno, Model model) {
	Pelicula pelicula = PeliculaService.getPeliculaById(id);
	pelicula.setNombre(nombre);
	pelicula.setDirector(director);
	pelicula.setFechaestreno(fechaestreno);
	PeliculaService.update(pelicula);
	List<Pelicula> listPeliculas= PeliculaService.getPeliculaListAll();
	model.addAttribute("peliculas",listPeliculas);
	return "PeliculasListar";
}
	

@GetMapping("/delete/{id}")	
public String eliminar(@PathVariable Long id, Model model) {
	PeliculaService.delete(id);
	List<Pelicula> listPeliculas= PeliculaService.getPeliculaListAll();
	model.addAttribute("peliculas",listPeliculas);
	return "PeliculasListar";
}




	
}
