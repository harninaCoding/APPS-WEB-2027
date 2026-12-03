package com.adorno.modelo;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

@Entity
public class Partido {
	public Long getId() {
		return id;
	}

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String EquipoUno;
	private String EquipoDos;

	// mappedby lo convierte en el lado inverso (no propietario)
	@ManyToMany(cascade = CascadeType.ALL, mappedBy = "partidos", fetch = FetchType.EAGER)
	private List<Persona> personas = new ArrayList<Persona>();

	public Partido() {
		super();
	}

	public List<Persona> getPersonas() {
		return personas;
	}

	public void setPersonas(List<Persona> personas) {
		this.personas = personas;
	}

	public Partido(String equipoUno, String equipoDos) {
		super();
		EquipoUno = equipoUno;
		EquipoDos = equipoDos;
	}

	@Override
	public int hashCode() {
		return Objects.hash(EquipoDos, EquipoUno, id);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Partido other = (Partido) obj;
		return Objects.equals(EquipoDos, other.EquipoDos) && Objects.equals(EquipoUno, other.EquipoUno)
				&& Objects.equals(id, other.id);
	}

	@Override
	public String toString() {
		return "Partido [id=" + id + ", EquipoUno=" + EquipoUno + ", EquipoDos=" + EquipoDos + "]"
		// caso 0
		;
		// caso 1
		// +" jugador "+ personas;
	}

	public void addPersona(Persona persona) {
		this.personas.add(persona);
	}

}
