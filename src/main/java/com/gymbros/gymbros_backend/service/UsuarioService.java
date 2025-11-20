package com.gymbros.gymbros_backend.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.gymbros.gymbros_backend.dto.UsuarioResponse;
import com.gymbros.gymbros_backend.entity.Usuario;
import com.gymbros.gymbros_backend.repository.UsuarioRepository;

@Service
public class UsuarioService {

	private final UsuarioRepository usuarioRepository;

	public UsuarioService(UsuarioRepository usuarioRepository) {
		this.usuarioRepository = usuarioRepository;
	}

	@Transactional(readOnly = true)
	public List<UsuarioResponse> listarUsuarios() {
		return usuarioRepository.findAll()
				.stream()
				.map(this::toResponse)
				.collect(Collectors.toList());
	}

	private UsuarioResponse toResponse(Usuario usuario) {
		return new UsuarioResponse(
				usuario.getId(),
				usuario.getNombre(),
				usuario.getEdad(),
				usuario.getGenero(),
				usuario.getCorreo(),
				usuario.getTiempoGim(),
				usuario.getObjetivo(),
				usuario.getHorario(),
				usuario.getFrecuenciaSem(),
				usuario.getIdGimnasio(),
				usuario.getBio(),
				usuario.getInstagram(),
				usuario.getUltimoLogin()
		);
	}
}
