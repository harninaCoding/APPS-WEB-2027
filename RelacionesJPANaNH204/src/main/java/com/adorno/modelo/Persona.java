package com.adorno.modelo;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

@Entity
public class Persona {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String nombre;
	private String apellidos;
	/*
	 * OJO. Este es el ejemplo bidireccional. Para que funcione
	 */
	@ManyToMany(fetch = FetchType.EAGER)
	// Esto se pone solo si quieres especificar el nombre de la tabla asociacion

	// @JoinTable(name = "mipersonaPartido", joinColumns = {
	// @JoinColumn(name = "persona_id") }, inverseJoinColumns = {
	// @JoinColumn(name = "partido_id") })

	private List<Partido> partidos = new ArrayList<>();

	public List<Partido> getPartidos() {
		return partidos;
	}

	public void setPartidos(List<Partido> partidos) {
		this.partidos = partidos;
	}

	public void addPartido(Partido partido) {
		this.partidos.add(partido);
	}

	public Partido get(int index) {
		return this.partidos.get(index);
	}

	public String getApellidos() {
		return apellidos;
	}

	public void setApellidos(String apellidos) {
		this.apellidos = apellidos;
	}

	public Persona(String nombre, String apellidos) {
		super();
		this.nombre = nombre;
		this.apellidos = apellidos;
		// this.partidos=new ArrayList<Partido>();
	}

	public Persona() {
		super();
	}

	@Override
	public String toString() {
		return "Persona [id=" + id + ", nombre=" + nombre + ", apellidos=" + apellidos + "]";
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public long getId() {
		return id;
	}

}
