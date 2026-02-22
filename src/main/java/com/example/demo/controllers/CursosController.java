package com.example.demo.controllers;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.demo.model.Cursos;

@Controller
@RequestMapping("/cursos")

public class CursosController {

	
	@GetMapping("cursos")
	
	public String Cursos(Model model) {
		
		List<Cursos> listCursos = new ArrayList<Cursos>();
		listCursos.add(new Cursos(1L,"LP I","10","4","Docente 1"));
		listCursos.add(new Cursos(2L,"LP II","20","3","Docente 2"));
		listCursos.add(new Cursos(3L,"LP III","30","2","Docente 3"));
		listCursos.add(new Cursos(4L,"LP IV","40","4","Docente 4"));
		
		model.addAttribute("cursos",listCursos);
		model.addAttribute("mensaje","Bienvenido a mi web");
		return "cursos";

	}

	
	
}
