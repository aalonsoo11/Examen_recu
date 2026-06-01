package com.example.examen.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Entity
@Table(name = "destrezas")
public class Destreza {

	
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String descripcion;

	private String aplicacion;

	private Integer poder;
 
    private Integer activa;
    
    private String habitante;
    


    public Destreza() {
        super();
    }

 
    public Destreza(String descripcion, String aplicacion, Integer poder, Integer activa, String habitante) {
        this.descripcion = descripcion;
        this.aplicacion = aplicacion;
        this.poder = poder;
        this.activa = activa;
        this.habitante = habitante;
    }


	public Long getId() {
		return id;
	}


	public void setId(Long id) {
		this.id = id;
	}


	public String getDescripcion() {
		return descripcion;
	}


	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}


	public String getAplicacion() {
		return aplicacion;
	}


	public void setAplicacion(String aplicacion) {
		this.aplicacion = aplicacion;
	}


	public Integer getPoder() {
		return poder;
	}


	public void setPoder(Integer poder) {
		this.poder = poder;
	}


	public Integer getActiva() {
		return activa;
	}


	public void setActiva(Integer activa) {
		this.activa = activa;
	}


	public String getHabitante() {
		return habitante;
	}


	public void setHabitante(String habitante) {
		this.habitante = habitante;
	}


	

}
