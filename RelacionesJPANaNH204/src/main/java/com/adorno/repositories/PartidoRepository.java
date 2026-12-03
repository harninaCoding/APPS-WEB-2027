package com.adorno.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

import com.adorno.modelo.Partido;

@Repository
public interface PartidoRepository extends JpaRepository<Partido, Long> {

}
