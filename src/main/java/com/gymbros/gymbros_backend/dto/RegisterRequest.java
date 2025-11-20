package com.gymbros.gymbros_backend.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

public record RegisterRequest(
        @NotBlank(message = "El nombre es obligatorio")
        String nombre,

        @NotNull(message = "La edad es obligatoria")
        @Positive(message = "La edad debe ser mayor a cero")
        Integer edad,

        String genero,

        @NotBlank(message = "El correo es obligatorio")
        @Email(message = "El correo no tiene un formato válido")
        String correo,

        @NotBlank(message = "La contraseña es obligatoria")
        @Size(min = 6, message = "La contraseña debe tener al menos 6 caracteres")
        String password,

        String tiempoGim,
        String objetivo,
        String horario,

        @PositiveOrZero(message = "La frecuencia semanal debe ser positiva")
        Integer frecuenciaSem,

        @Positive(message = "El gimnasio debe ser un identificador válido")
        Long idGimnasio,
        String bio,
        String instagram
) {
}
