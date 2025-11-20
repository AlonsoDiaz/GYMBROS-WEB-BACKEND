package com.gymbros.gymbros_backend.service;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.gymbros.gymbros_backend.dto.AuthResponse;
import com.gymbros.gymbros_backend.dto.LoginRequest;
import com.gymbros.gymbros_backend.dto.RegisterRequest;
import com.gymbros.gymbros_backend.entity.Usuario;
import com.gymbros.gymbros_backend.repository.UsuarioRepository;

@Service
public class AuthService {

	private final UsuarioRepository usuarioRepository;
	private final PasswordEncoder passwordEncoder;

	public AuthService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
		this.usuarioRepository = usuarioRepository;
		this.passwordEncoder = passwordEncoder;
	}

	@Transactional
	public AuthResponse register(RegisterRequest request) {
		String correoNormalizado = request.correo().trim().toLowerCase();
		if (usuarioRepository.existsByCorreo(correoNormalizado)) {
			throw new ResponseStatusException(HttpStatus.CONFLICT, "El correo ya está registrado");
		}

		Usuario nuevoUsuario = Usuario.builder()
				.nombre(request.nombre())
				.edad(request.edad())
				.genero(request.genero())
				.correo(correoNormalizado)
				.contrasena(passwordEncoder.encode(request.password()))
				.tiempoGim(request.tiempoGim())
				.objetivo(request.objetivo())
				.horario(request.horario())
				.frecuenciaSem(request.frecuenciaSem())
				.idGimnasio(request.idGimnasio())
				.bio(request.bio())
				.instagram(request.instagram())
				.build();

		Usuario guardado = usuarioRepository.save(nuevoUsuario);

		return new AuthResponse(
				guardado.getId(),
				guardado.getNombre(),
				guardado.getCorreo(),
				"Registro exitoso"
		);
	}

	@Transactional
	public AuthResponse login(LoginRequest request) {
		String correoNormalizado = request.correo().trim().toLowerCase();
		Usuario usuario = usuarioRepository.findByCorreo(correoNormalizado)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Credenciales inválidas"));

		if (!passwordEncoder.matches(request.password(), usuario.getContrasena())) {
			throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Credenciales inválidas");
		}

		usuario.setUltimoLogin(LocalDateTime.now());
		usuarioRepository.save(usuario);

		return new AuthResponse(
				usuario.getId(),
				usuario.getNombre(),
				usuario.getCorreo(),
				"Inicio de sesión exitoso"
		);
	}
}
