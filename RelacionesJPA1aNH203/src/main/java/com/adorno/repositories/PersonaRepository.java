package com.adorno.repositories;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

import com.adorno.modelo.Persona;

@Repository
public interface PersonaRepository extends PagingAndSortingRepository<Persona,Long> {

}
