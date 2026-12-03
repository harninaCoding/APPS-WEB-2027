package com.adorno.modelo;

import jakarta.persistence.Embeddable;

/*
 * @Embeddable es literalmente la traducción directa en JPA del concepto de Value Object (VO) de Domain-Driven Design (DDD).
 */
@Embeddable
public class Movil {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String numero;
	private boolean movil;

	public Movil(String numero, boolean movil) {
		super();
		this.numero = numero;
		this.movil = movil;
	}

	public Movil() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "Telefono [numero=" + numero + ", movil=" + movil + "]";
	}

}
