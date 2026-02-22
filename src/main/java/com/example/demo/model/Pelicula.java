package com.example.demo.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="pelicula")
public class Pelicula {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	public Long idPelicula;
	
	@Column(name="nombre", nullable=false)
	public String nombre;
	
	@Column(name="director", nullable=false)
	public String director;
	
	@Column(name="fechaestreno", nullable=false)
	public LocalDate fechaestreno;
	
			
	

	public Pelicula() {
		super();
	}




	public Pelicula(Long idPelicula, String nombre, String director, LocalDate fechaestreno) {
		super();
		this.idPelicula = idPelicula;
		this.nombre = nombre;
		this.director = director;
		this.fechaestreno = fechaestreno;
	}




	public Long getIdPelicula() {
		return idPelicula;
	}




	public void setIdPelicula(Long idPelicula) {
		this.idPelicula = idPelicula;
	}




	public String getNombre() {
		return nombre;
	}




	public void setNombre(String nombre) {
		this.nombre = nombre;
	}




	public String getDirector() {
		return director;
	}




	public void setDirector(String director) {
		this.director = director;
	}




	public LocalDate getFechaestreno() {
		return fechaestreno;
	}




	public void setFechaestreno(LocalDate fechaestreno) {
		this.fechaestreno = fechaestreno;
	}



	
	
	
}
