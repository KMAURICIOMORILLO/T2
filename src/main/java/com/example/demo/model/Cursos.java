package com.example.demo.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="cursoantiguo")

public class Cursos {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	public Long idCurso;
	
	@Column(name="nombre",nullable=false)
	public String nombre;
	
	@Column(name="codigo",nullable=false)
	public String codigo;
	
	@Column(name="creditos",nullable=false)
	public String creditos;
	
	@Column(name="docente",nullable=false)
	public String docente;

	public Cursos(Long idCurso, String nombre, String codigo, String creditos, String docente) {
		super();
		this.idCurso = idCurso;
		this.nombre = nombre;
		this.codigo = codigo;
		this.creditos = creditos;
		this.docente = docente;
	}

	public Long getIdCurso() {
		return idCurso;
	}

	public void setIdCurso(Long idCurso) {
		this.idCurso = idCurso;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getCodigo() {
		return codigo;
	}

	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	public String getCreditos() {
		return creditos;
	}

	public void setCreditos(String creditos) {
		this.creditos = creditos;
	}

	public String getDocente() {
		return docente;
	}

	public void setDocente(String docente) {
		this.docente = docente;
	}
	

	
	
	
	
	
}