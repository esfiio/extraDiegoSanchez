package com.example.SanchezDiego.repository;

import com.example.SanchezDiego.model.Persona;
import com.example.SanchezDiego.service.MyService;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PersonaRepository extends JpaRepository<Persona, Long> {

    Persona findById();
}
