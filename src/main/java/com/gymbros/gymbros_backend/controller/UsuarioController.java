package com.gymbros.gymbros_backend.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gymbros.gymbros_backend.dto.UsuarioResponse;
import com.gymbros.gymbros_backend.service.UsuarioService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/usuarios")
@CrossOrigin(origins = "*")
@Tag(name = "Usuarios", description = "Listado de usuarios registrados en la plataforma")
public class UsuarioController {

	private final UsuarioService usuarioService;

	public UsuarioController(UsuarioService usuarioService) {
		this.usuarioService = usuarioService;
	}

	@GetMapping
	@Operation(summary = "Obtener todos los usuarios")
	@ApiResponse(responseCode = "200", description = "Listado obtenido con éxito",
			content = @Content(schema = @Schema(implementation = UsuarioResponse.class)))
	public ResponseEntity<List<UsuarioResponse>> listarUsuarios() {
		return ResponseEntity.ok(usuarioService.listarUsuarios());
	}
}
