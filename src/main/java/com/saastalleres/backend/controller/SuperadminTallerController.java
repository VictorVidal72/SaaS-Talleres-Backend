package com.saastalleres.backend.controller;

import com.saastalleres.backend.dto.superadmin.TallerAdminResponseDTO;
import com.saastalleres.backend.dto.superadmin.TallerCreateRequestDTO;
import com.saastalleres.backend.dto.superadmin.TallerUpdateRequestDTO;
import com.saastalleres.backend.service.SuperadminTallerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Controlador de plataforma para la administración global de talleres
 * (alta, consulta, edición, activación/desactivación y baja lógica).
 */
@RestController
@RequestMapping("/api/v1/superadmin/talleres")
@RequiredArgsConstructor
@PreAuthorize("hasRole('SUPERADMIN')")
public class SuperadminTallerController {

    private final SuperadminTallerService superadminTallerService;

    @GetMapping
    public ResponseEntity<List<TallerAdminResponseDTO>> listarTodos() {
        return ResponseEntity.ok(superadminTallerService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TallerAdminResponseDTO> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(superadminTallerService.obtenerPorId(id));
    }

    @PostMapping
    public ResponseEntity<TallerAdminResponseDTO> crear(@Valid @RequestBody TallerCreateRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(superadminTallerService.crear(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TallerAdminResponseDTO> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody TallerUpdateRequestDTO dto
    ) {
        return ResponseEntity.ok(superadminTallerService.actualizar(id, dto));
    }

    @PatchMapping("/{id}/estado")
    public ResponseEntity<TallerAdminResponseDTO> cambiarEstado(
            @PathVariable Long id,
            @RequestParam boolean activo
    ) {
        return ResponseEntity.ok(superadminTallerService.cambiarEstado(id, activo));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        superadminTallerService.desactivarParaBaja(id);
        return ResponseEntity.noContent().build();
    }
}