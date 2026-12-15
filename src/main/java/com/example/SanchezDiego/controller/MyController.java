package com.example.SanchezDiego.controller;

import com.example.SanchezDiego.controller.dto.PersonaDTO;
import com.example.SanchezDiego.model.Persona;
import com.example.SanchezDiego.service.MyService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/controller")
@CrossOrigin("*")
public class MyController {

    private final MyService servicio;

    public MyController(MyService servicio) {
        this.servicio = servicio;
    }

    @PostMapping("/persona")
    public ResponseEntity<Persona> Registrar(@RequestBody @Valid PersonaDTO payload){
        return ResponseEntity.status(201).body(servicio.Registrar(payload));
    }

    @PatchMapping("/persona/{id}")
    public ResponseEntity<Persona> Actualizar(@RequestBody @Valid PersonaDTO payload, @PathVariable Long id){
        return ResponseEntity.status(201).body(servicio.Actualizar(payload, id));
    }

    @GetMapping("/persona")
    public ResponseEntity<List<Persona>> ConsultarTodos() {
        return ResponseEntity.status(201).body(servicio.ConsultarTodos());
    }

    @GetMapping("/persona/{id}")
    public ResponseEntity<Persona> ConsultarPorId(@PathVariable Long id){
        return ResponseEntity.status(201).body(servicio.ConsultarPorID(id));
    }
}
