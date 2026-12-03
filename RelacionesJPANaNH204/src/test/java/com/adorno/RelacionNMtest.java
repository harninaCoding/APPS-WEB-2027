package com.adorno;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.adorno.modelo.Partido;
import com.adorno.modelo.Persona;
import com.adorno.repositories.PartidoRepository;
import com.adorno.repositories.PersonaRepository;

@SpringBootTest
class RelacionNMtest {
	@Autowired
	PersonaRepository personaRepository;

	@Autowired
	PartidoRepository partidoRepository;

	/*
	 * PersistentBag es la clase interna que usa Hibernate para implementar
	 * java.util.List cuando recupera una entidad
	 * desde la base de datos.
	 * Sirve para dos cosas principales:
	 * Carga perezosa (LAZY):
	 * 
	 * Cuando haces un findById(...), Hibernate no carga automáticamente los
	 * elementos de un @ManyToMany para no hacer
	 * consultas innecesarias. En su lugar, mete un PersistentBag "sin inicializar"
	 * (por eso en el depurador ves su
	 * campo interno bag = null).
	 * En el momento en que tu código toca la lista (por ejemplo .size(), .get(0) o
	 * un for), el PersistentBag
	 * intercepta la llamada, lanza el SELECT contra la BBDD y rellena ese bag
	 * interno. (Si la sesión/transacción
	 * ya se cerró, lanza LazyInitializationException).
	 * 
	 * Detección de cambios (dirty checking):
	 * El PersistentBag vigila si añades o quitas elementos de la lista para saber
	 * qué INSERT o DELETE debe ejecutar
	 * en la tabla intermedia cuando se sincronice con la base de datos.
	 * Asi que vamos a probar fetch en EAGER
	 */
    @Test 
	void test() {
		Persona persona = new Persona("Julio", "Cantines");
		persona = personaRepository.save(persona);
		System.out.println(persona.getId());
		Partido partido = new Partido("lugo", "Celta");
		partido = partidoRepository.save(partido);
		persona.addPartido(partido);
		persona = personaRepository.save(persona);
		// Al ser eager ya veras los partidos en persona
		persona = personaRepository.findById(persona.getId()).get();
		// El lado del mappedBy no necesita save y tampoco add persona
		// porque no es el propietariod e la
		// partido.addPersona(persona);
		Optional<Partido> byId = partidoRepository.findById(partido.getId());
		assertNotNull(byId.get().getPersonas());
		assertFalse(byId.get().getPersonas().isEmpty());
	}

}
