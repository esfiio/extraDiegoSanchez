package com.example.SanchezDiego.controller.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PersonaDTO {

    @NotBlank(message = "el nombre no puede estar vacio")
    private String nombre;

    @NotBlank(message = "el primer apellido no puede estar vacio")
    private String primerApellido;

    private String segundoApellido;

    @NotNull
    @Min(value = 18, message = "la edad minima es 18")
    private Integer edad;

    @Email(message = "no es el formato correcto")
    private String correo;
}
