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

import com.example.demo.model.Empresa;
import com.example.demo.service.EmpresaService;

@Controller
@RequestMapping("/empresa")
public class EmpresaController {

	
	@Autowired
	private EmpresaService empresaService;
	
	@GetMapping("/list")
	public String list (Model model) {
		
		List<Empresa> listEmpresas =  empresaService.getEmpresaListAll();
		
		System.out.println("LISTA EMPRESAS");
		
		for(Empresa empresa: listEmpresas) {
			System.out.println(empresa.getIdEmpresa());
			System.out.println(empresa.getNombre());
		}
		
		model.addAttribute("empresas",listEmpresas);
	
		return "empresaListar";
	}
		
		
	@GetMapping("/register")	
	public String register() {
		return "EmpresaRegistrar";
	}
		
		
	@PostMapping("/register")
	public String registerEmpresa(@RequestParam("nombreEmpresa")String nombre, Model model) {
		Empresa empresa = new Empresa();
		empresa.setNombre(nombre);
		empresaService.register(empresa);
		List<Empresa> listEmpresas= empresaService.getEmpresaListAll();
		model.addAttribute("empresas",listEmpresas);
		return "empresaListar";
	}
	
	
	
	@GetMapping("/edit/{id}")	
	public String getEmpresa(@PathVariable Long id, Model model) {
		Empresa empresa= empresaService.getEmpresaById(id);
		model.addAttribute("empresa",empresa);
		return "EmpresaEditar";
	}
	
	
	
@PostMapping("/edit")
public String updateEmpresa(@RequestParam("id") Long id, @RequestParam("nombreEmpresa")String nombre, Model model) {
	Empresa empresa = empresaService.getEmpresaById(id);
	empresa.setNombre(nombre);
	empresaService.update(empresa);
	List<Empresa> listEmpresas= empresaService.getEmpresaListAll();
	model.addAttribute("empresas",listEmpresas);
	return "empresaListar";
}

	
@GetMapping("/delete/{id}")	
public String eliminar(@PathVariable Long id, Model model) {
	empresaService.delete(id);
	List<Empresa> listEmpresas= empresaService.getEmpresaListAll();
	model.addAttribute("empresas",listEmpresas);
	return "empresaListar";
}
	
	
	
	
}
