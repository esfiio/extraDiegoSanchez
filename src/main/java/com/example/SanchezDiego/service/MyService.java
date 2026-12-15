package com.example.SanchezDiego.service;

import com.example.SanchezDiego.controller.dto.PersonaDTO;
import com.example.SanchezDiego.model.Persona;
import com.example.SanchezDiego.repository.PersonaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MyService {

    private final PersonaRepository personaRepository;

    public MyService(PersonaRepository personaRepository) {
        this.personaRepository = personaRepository;
    }


    public Persona Registrar(PersonaDTO payload) {

        Persona persona = new Persona();

        persona.setNombre(payload.getNombre());
        persona.setPrimerApellido(payload.getPrimerApellido());
        persona.setSegundoApellido(payload.getSegundoApellido());
        persona.setEdad(payload.getEdad());
        persona.setCorreo(payload.getCorreo());

        return personaRepository.save(persona);
    }

    public Persona Actualizar(PersonaDTO payload, Long id) {

        Persona persona = personaRepository.findById(id).orElseThrow( () -> new RuntimeException("persona no encontrada"));

        persona.setNombre(payload.getNombre());
        persona.setPrimerApellido(payload.getPrimerApellido());
        persona.setSegundoApellido(payload.getSegundoApellido());
        persona.setEdad(payload.getEdad());
        persona.setCorreo(payload.getCorreo());

        return personaRepository.save(persona);
    }

    public List<Persona> ConsultarTodos(){
        return personaRepository.findAll();
    }

    public Persona ConsultarPorID(Long id) {

        return personaRepository.findById(id).orElseThrow( () -> new RuntimeException("persona no encontrada"));
    }

}


