package com.example.SanchezDiego.controller;

import com.example.SanchezDiego.controller.dto.PersonaDTO;
import com.example.SanchezDiego.model.Persona;
import com.example.SanchezDiego.service.MyService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/controller")
@CrossOrigin("*")
public class MyController {

    private final MyService servicio;

    public MyController(MyService servicio) {
        this.servicio = servicio;
    }

    @PostMapping
    public ResponseEntity<MyService> post(@RequestBody @Valid PersonaDTO payload){
        return ResponseEntity.status(201).body(servicio.Registrar(payload));
    }

    @PostMapping
    public ResponseEntity<MyService> post(@RequestBody @Valid PersonaDTO payload){
        return ResponseEntity.status(201).body(servicio.Actualizar(payload));
    }

    @PostMapping
    public ResponseEntity<MyService> post(@RequestBody @Valid PersonaDTO payload){
        return ResponseEntity.status(201).body(servicio.ConsultarPorID());
    }
}
