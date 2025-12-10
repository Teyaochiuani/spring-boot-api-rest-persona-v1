package com.persona.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.persona.modelo.Persona;
import com.persona.service.IPersonaService;
import org.springframework.web.bind.annotation.PutMapping;


@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping({"personas"})
public class PersonaController {
	 

	
	@Autowired
	private IPersonaService service;
	

//	http://localhost:7575/personas/listar
	@GetMapping("listar")
	public List<Persona> listarPersonas(){
		List<Persona> personas = (List<Persona>) service.listPersona();
		return personas;
	}
//	http://localhost:7575/personas/105
	@GetMapping("/{id}")
	public ResponseEntity<Persona> getPersonaById(@PathVariable int id){
		Optional<Persona> persona = service.getPersonaById(id);
		if (persona.isPresent()) {
			return ResponseEntity.ok(persona.get());
		} else {
			return ResponseEntity.notFound().build();
		}
		
	}
	
//	POST http://localhost:7575/personas
//	{"nombre":"LUIS MIGUEL", "telefono":"91919291"}
	@PostMapping
	public ResponseEntity<Persona> agregarPersona(@RequestBody Persona persona){
		persona = service.savePersona(persona);
		return new ResponseEntity<>(persona, HttpStatus.CREATED); 
	}
	
	
//	ENDPOINT, PUT: http://localhost:7575/personas/1
//	FORMAT JSON:  {"nombre":"LUIS MIGUEL", "telefono":"91919291"}
	@PutMapping("/{id}")
	public ResponseEntity<Persona> modificarPersona(@RequestBody Persona persona, @PathVariable int id){
		persona.setId(id);
		persona = service.savePersona(persona);
		//RETORNA SATATUS 201 CREATE IS ACTUALIZO EL DATO
		return new ResponseEntity<>(persona,HttpStatus.CREATED);
	}	
	
//	ENDPOINT, DELETE: http://localhost:7575/personas/1
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> eliminarPersona(@PathVariable int id){
		Optional<Persona> persona = service.getPersonaById(id);
		if (persona.isPresent()) {
			service.deletePersona(id);
//			RETORNA STATUS 200 OK 
			return ResponseEntity.ok().build();
		} else {
//			RESPONDE CON 404 NOT FOUND
			return ResponseEntity.notFound().build();
		}
	}
}
