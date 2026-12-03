package com.adorno.modelo;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;

@Entity
public class Persona {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String nombre;
	private String apellidos;
	/*
	 * PERSIST: Al guardar un padre nuevo, guarda también sus hijos nuevos (INSERT).
	 * 
	 * MERGE: Al actualizar un padre existente, actualiza también los cambios de sus
	 * hijos (UPDATE).
	 * 
	 * REMOVE: Al borrar el padre, borra también todos sus hijos (DELETE). Si no lo
	 * pones, actúa como RESTRICT.
	 * 
	 * REFRESH: Al recargar los datos del padre desde la BD, recarga también los de
	 * sus hijos (SELECT, descartando cambios en memoria).
	 * 
	 * DETACH: Al desconectar el padre de la sesión de JPA para dejar de vigilar sus
	 * cambios, desconecta también a sus hijos.
	 */
	@OneToMany(cascade=CascadeType.PERSIST,mappedBy = "persona")
	private List<Pedido> pedidos;

	private List<Telefono> telefonos;
	@ElementCollection
	@CollectionTable(name = "moviles", joinColumns = @JoinColumn(name = "persona"))
    private List<Movil> moviles = new ArrayList<>();
	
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

}
