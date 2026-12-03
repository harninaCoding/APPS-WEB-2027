package com.adorno.modelo;

import java.io.Serializable;


public class Telefono implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String numero;
	private boolean movil;

	public Telefono(String numero, boolean movil) {
		super();
		this.numero = numero;
		this.movil = movil;
	}

	public Telefono() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "Telefono [numero=" + numero + ", movil=" + movil + "]";
	}

}
