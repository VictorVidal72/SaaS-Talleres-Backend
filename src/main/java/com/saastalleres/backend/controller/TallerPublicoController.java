package com.saastalleres.backend.controller;

import com.saastalleres.backend.dto.taller.TallerPublicoResponseDTO;
import com.saastalleres.backend.service.TallerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/public/talleres")
@RequiredArgsConstructor
public class TallerPublicoController {

    private final TallerService tallerService;

    @GetMapping
    public ResponseEntity<List<TallerPublicoResponseDTO>> listarTalleres() {
        List<TallerPublicoResponseDTO> talleres = tallerService.listarTalleresPublicos();
        return ResponseEntity.ok(talleres);
    }

    @GetMapping("/{slug}")
    public ResponseEntity<TallerPublicoResponseDTO> obtenerTallerPorSlug(@PathVariable String slug) {
        TallerPublicoResponseDTO taller = tallerService.obtenerTallerPorSlug(slug);
        return ResponseEntity.ok(taller);
    }
}