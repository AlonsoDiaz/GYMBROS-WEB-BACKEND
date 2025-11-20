package com.gymbros.gymbros_backend.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gymbros.gymbros_backend.dto.GimnasioResponse;
import com.gymbros.gymbros_backend.service.GimnasioService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/gimnasios")
@CrossOrigin(origins = "*")
@Tag(name = "Gimnasios", description = "Catálogo de gimnasios disponibles para vincular en el registro")
public class GimnasioController {

    private final GimnasioService gimnasioService;

    public GimnasioController(GimnasioService gimnasioService) {
        this.gimnasioService = gimnasioService;
    }

    @GetMapping
    @Operation(summary = "Listar gimnasios habilitados")
    @ApiResponse(responseCode = "200", description = "Listado de gimnasios",
            content = @Content(schema = @Schema(implementation = GimnasioResponse.class)))
    public ResponseEntity<List<GimnasioResponse>> listarGimnasios() {
        return ResponseEntity.ok(gimnasioService.listarGimnasios());
    }
}
