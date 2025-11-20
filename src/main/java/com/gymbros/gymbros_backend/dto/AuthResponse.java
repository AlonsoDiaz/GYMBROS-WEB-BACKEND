package com.gymbros.gymbros_backend.dto;

public record AuthResponse(
        Long id,
        String nombre,
        String correo,
        String mensaje
) {
}
