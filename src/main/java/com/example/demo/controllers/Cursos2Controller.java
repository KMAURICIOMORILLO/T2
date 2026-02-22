package com.example.demo.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.model.Cursos2;
import com.example.demo.model.Empresa;
import com.example.demo.service.Cursos2Service;

@Controller
@RequestMapping("/curso")
public class Cursos2Controller {

	
	@Autowired
	private Cursos2Service Cursos2Service;
	
	@GetMapping("/list")
	public String list (Model model) {
		
		List<Cursos2> listCursos2 =  Cursos2Service.getCursos2ListAll();
			
		model.addAttribute("cursos",listCursos2);
	
		return "CursosListar";
	}
	
	
	
	@GetMapping("/register")	
	public String register() {
		return "CursosRegistrar";
	}
	
	
	@PostMapping("/register")
	public String registerCursos(@RequestParam("nombreCurso")String nombre,int creditos, String docente, Model model) {
		Cursos2 curso = new Cursos2();
		curso.setNombre(nombre);
		Cursos2Service.register(curso);
		List<Cursos2> listCursos2= Cursos2Service.getCursos2ListAll();
		model.addAttribute("cursos",listCursos2);
		return "CursosListar";
	}
	
	
	@GetMapping("/edit/{id}")	
	public String getEmpresa(@PathVariable Long id, Model model) {
		Cursos2 curso= Cursos2Service.getCursos2ById(id);
		model.addAttribute("curso",curso);
		return "CursosEditar";
	}
	
	
	
@PostMapping("/edit")
public String updateCursos(@RequestParam("id") Long id, @RequestParam("nombreCurso")String nombre,int creditos, String docente, Model model) {
	Cursos2 curso = Cursos2Service.getCursos2ById(id);
	curso.setNombre(nombre);
	Cursos2Service.update(curso);
	List<Cursos2> listCursos2= Cursos2Service.getCursos2ListAll();
	model.addAttribute("curso",listCursos2);
	return "CursosListar";
}
	

@GetMapping("/delete/{id}")	
public String eliminar(@PathVariable Long id, Model model) {
	Cursos2Service.delete(id);
	List<Cursos2> listCursos2= Cursos2Service.getCursos2ListAll();
	model.addAttribute("curso",listCursos2);
	return "CursosListar";
}




	
}
