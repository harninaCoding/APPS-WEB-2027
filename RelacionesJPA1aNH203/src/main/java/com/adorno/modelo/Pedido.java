package com.adorno.modelo;

import java.time.LocalDate;
import java.util.Objects;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Pedido {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private LocalDate localDate;
	private double aoumnt;
	@ManyToOne
	@JoinColumn(name="persona")
	private Persona persona;
	
	public Persona getPersona() {
		return persona;
	}

	public void setPersona(Persona persona) {
		this.persona = persona;
	}


	public Pedido(LocalDate localDate, double aoumnt, Persona persona) {
		super();
		this.localDate = localDate;
		this.aoumnt = aoumnt;
//		this.persona = persona;
	}

	public Pedido() {
		super();
	}

	public LocalDate getLocalDate() {
		return localDate;
	}

	public void setLocalDate(LocalDate localDate) {
		this.localDate = localDate;
	}

	public double getAoumnt() {
		return aoumnt;
	}

	public void setAoumnt(double aoumnt) {
		this.aoumnt = aoumnt;
	}

	@Override
	public int hashCode() {
		return Objects.hash(aoumnt, id, localDate);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Pedido other = (Pedido) obj;
		return Double.doubleToLongBits(aoumnt) == Double.doubleToLongBits(other.aoumnt) && Objects.equals(id, other.id)
				&& Objects.equals(localDate, other.localDate);
	}

//	@Override
//	public String toString() {
//		return "Pedido [id=" + id + ", localDate=" + localDate + ", aoumnt=" + aoumnt + "]"+" del cliente con id "+persona.getNombre();
//	}

}
