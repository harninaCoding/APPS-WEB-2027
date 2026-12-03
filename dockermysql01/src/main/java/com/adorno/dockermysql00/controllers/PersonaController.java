package com.adorno.dockermysql00.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.adorno.dockermysql00.model.Persona;
import com.adorno.dockermysql00.model.PersonaRepository;

@RestController
public class PersonaController {

    private final PersonaRepository personaRepository;


    public PersonaController(PersonaRepository personaRepository) {
        this.personaRepository = personaRepository;
    }

    @GetMapping("all")
    public List<Persona> getAll(){
        return personaRepository.findAll();
    }

    @PostMapping("one")
    public boolean addOne(@RequestBody Persona persona){
        return personaRepository.save(persona)!=null;
    }
}
