package com.gymbros.gymbros_backend.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.gymbros.gymbros_backend.dto.GimnasioResponse;
import com.gymbros.gymbros_backend.repository.GimnasioRepository;

@Service
public class GimnasioService {

    private final GimnasioRepository gimnasioRepository;

    public GimnasioService(GimnasioRepository gimnasioRepository) {
        this.gimnasioRepository = gimnasioRepository;
    }

    @Transactional(readOnly = true)
    public List<GimnasioResponse> listarGimnasios() {
        return gimnasioRepository.findAll().stream()
            .map(gimnasio -> new GimnasioResponse(gimnasio.getId(), gimnasio.getNombre()))
            .collect(Collectors.toList());
    }
}
