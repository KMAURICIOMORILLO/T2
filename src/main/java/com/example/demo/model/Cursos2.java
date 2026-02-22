package com.example.demo.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="curso")

public class Cursos2 {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	public Long idCurso;
	
	@Column(name="nombre",nullable=false)
	public String nombre;
	
	@Column(name="creditos",nullable=false)
	public int creditos;
	
	@Column(name="docente",nullable=false)
	public String docente;

	
	

	public Cursos2() {
		super();
	}



	public Cursos2(Long idCurso, String nombre, int creditos, String docente) {
		super();
		this.idCurso = idCurso;
		this.nombre = nombre;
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


	public int getCreditos() {
		return creditos;
	}


	public void setCreditos(int creditos) {
		this.creditos = creditos;
	}


	public String getDocente() {
		return docente;
	}


	public void setDocente(String docente) {
		this.docente = docente;
	}

		
}