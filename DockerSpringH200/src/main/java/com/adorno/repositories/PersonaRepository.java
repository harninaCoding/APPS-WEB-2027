package com.adorno.repositories;

import java.util.List;

import org.springframework.data.repository.CrudRepository;

import com.adorno.model.Persona;

public interface PersonaRepository extends CrudRepository<Persona,Long> {
    public List<Persona> findAll();
}
