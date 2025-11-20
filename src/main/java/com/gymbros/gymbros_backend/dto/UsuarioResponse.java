package com.gymbros.gymbros_backend.dto;

import java.time.LocalDateTime;

public record UsuarioResponse(
        Long id,
        String nombre,
        Integer edad,
        String genero,
        String correo,
        String tiempoGim,
        String objetivo,
        String horario,
        Integer frecuenciaSem,
        Long idGimnasio,
        String bio,
        String instagram,
        LocalDateTime ultimoLogin
) {
}
