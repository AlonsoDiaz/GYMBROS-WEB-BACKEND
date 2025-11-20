package com.gymbros.gymbros_backend.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gymbros.gymbros_backend.dto.AuthResponse;
import com.gymbros.gymbros_backend.dto.LoginRequest;
import com.gymbros.gymbros_backend.dto.RegisterRequest;
import com.gymbros.gymbros_backend.service.AuthService;

import jakarta.validation.Valid;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/auth")
@Validated
@CrossOrigin(origins = "*")
@Tag(name = "Autenticación", description = "Endpoints para registrar e iniciar sesión de usuarios")
public class AuthController {

	private final AuthService authService;

	public AuthController(AuthService authService) {
		this.authService = authService;
	}

	@PostMapping("/register")
	@Operation(summary = "Registrar un nuevo usuario")
	@ApiResponses({
			@ApiResponse(responseCode = "201", description = "Usuario registrado correctamente",
					content = @Content(schema = @Schema(implementation = AuthResponse.class))),
			@ApiResponse(responseCode = "409", description = "El correo ya está registrado",
					content = @Content(schema = @Schema(hidden = true)))
	})
	public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {
		AuthResponse response = authService.register(request);
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}

	@PostMapping("/login")
	@Operation(summary = "Iniciar sesión de un usuario registrado")
	@ApiResponses({
			@ApiResponse(responseCode = "200", description = "Credenciales válidas",
					content = @Content(schema = @Schema(implementation = AuthResponse.class))),
			@ApiResponse(responseCode = "401", description = "Credenciales inválidas",
					content = @Content(schema = @Schema(hidden = true)))
	})
	public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
		AuthResponse response = authService.login(request);
		return ResponseEntity.ok(response);
	}
}
