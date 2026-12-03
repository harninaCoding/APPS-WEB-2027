package com.adorno.repositories;

import java.util.List;

import org.springframework.data.repository.PagingAndSortingRepository;

import com.adorno.modelo.Pedido;
import com.adorno.modelo.Persona;

public interface PedidoRepository extends PagingAndSortingRepository<Pedido, Long> {
	public List<Pedido> findByPersona(Persona persona);

}
