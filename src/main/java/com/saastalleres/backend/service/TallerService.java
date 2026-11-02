package com.saastalleres.backend.service;

import com.saastalleres.backend.domain.entity.Taller;
import com.saastalleres.backend.dto.taller.TallerPublicoResponseDTO;
import com.saastalleres.backend.dto.taller.TallerMapper;
import com.saastalleres.backend.repository.TallerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TallerService {

    private final TallerRepository tallerRepository;
    private final TallerMapper tallerMapper;

    @Transactional(readOnly = true)
    public List<TallerPublicoResponseDTO> listarTalleresPublicos() {
        return tallerRepository.findByActivoTrue().stream()
                .map(tallerMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public TallerPublicoResponseDTO obtenerTallerPorSlug(String slug) {
        Taller taller = tallerRepository.findBySlug(slug)
                .orElseThrow(() -> new RuntimeException("Taller no encontrado con slug: " + slug));
        return tallerMapper.toResponseDTO(taller);
    }
}