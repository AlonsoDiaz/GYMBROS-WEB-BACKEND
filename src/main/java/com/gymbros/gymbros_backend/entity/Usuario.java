package com.gymbros.gymbros_backend.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "USUARIOS", schema = "SYSTEM")
public class Usuario {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_USUARIO")
	private Long id;

	@Column(name = "NOMBRE", nullable = false)
	private String nombre;

	@Column(name = "EDAD", nullable = false)
	private Integer edad;

	@Column(name = "GENERO")
	private String genero;

	@Column(name = "CORREO", nullable = false, unique = true)
	private String correo;

	@Column(name = "CONTRASENA", nullable = false)
	private String contrasena;

	@Column(name = "FOTO_PERFIL")
	private String fotoPerfil;

	@Column(name = "TIEMPO_GIM")
	private String tiempoGim;

	@Column(name = "OBJETIVO")
	private String objetivo;

	@Column(name = "HORARIO")
	private String horario;

	@Column(name = "FRECUENCIA_SEM")
	private Integer frecuenciaSem;

	@Column(name = "ID_GIMNASIO")
	private Long idGimnasio;

	@Column(name = "BIO")
	private String bio;

	@Column(name = "INSTAGRAM")
	private String instagram;

	@Column(name = "ULTIMO_LOGIN")
	private LocalDateTime ultimoLogin;
}
