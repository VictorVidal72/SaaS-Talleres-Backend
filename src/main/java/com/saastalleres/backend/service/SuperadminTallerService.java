package com.saastalleres.backend.service;

import com.saastalleres.backend.domain.entity.Taller;
import com.saastalleres.backend.dto.superadmin.TallerAdminMapper;
import com.saastalleres.backend.dto.superadmin.TallerAdminResponseDTO;
import com.saastalleres.backend.dto.superadmin.TallerCreateRequestDTO;
import com.saastalleres.backend.dto.superadmin.TallerUpdateRequestDTO;
import com.saastalleres.backend.repository.TallerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;

/**
 * Servicio de aplicación responsable de la gestión global de talleres
 * (inquilinos/tenants) desde la consola de SuperAdmin.
 */
@Service
@RequiredArgsConstructor
public class SuperadminTallerService {

    private final TallerRepository tallerRepository;
    private final TallerAdminMapper tallerAdminMapper;

    /**
     * Lista todos los talleres registrados en la plataforma (activos e inactivos).
     */
    @Transactional(readOnly = true)
    public List<TallerAdminResponseDTO> listarTodos() {
        return tallerRepository.findAll()
                .stream()
                .map(tallerAdminMapper::toResponseDTO)
                .toList();
    }

    /**
     * Obtiene el detalle administrativo de un taller por su identificador.
     */
    @Transactional(readOnly = true)
    public TallerAdminResponseDTO obtenerPorId(Long id) {
        Taller taller = buscarTaller(id);
        return tallerAdminMapper.toResponseDTO(taller);
    }

    /**
     * Da de alta un nuevo taller garantizando unicidad de CIF y slug.
     */
    @Transactional
    public TallerAdminResponseDTO crear(TallerCreateRequestDTO dto) {
        String cifNormalizado = tallerAdminMapper.normalizarCif(dto.cif());
        if (tallerRepository.existsByCif(cifNormalizado)) {
            throw new IllegalArgumentException("Ya existe un taller registrado con el CIF: " + cifNormalizado);
        }

        Taller taller = tallerAdminMapper.toEntity(dto);
        if (taller.getSlug().isBlank()) {
            throw new IllegalArgumentException("No se pudo generar un slug válido para el taller");
        }
        if (tallerRepository.existsBySlug(taller.getSlug())) {
            throw new IllegalArgumentException("Ya existe un taller registrado con el slug: " + taller.getSlug());
        }

        Taller tallerGuardado = tallerRepository.save(taller);
        return tallerAdminMapper.toResponseDTO(tallerGuardado);
    }

    /**
     * Actualiza los datos comerciales, de contacto y horarios de un taller existente.
     */
    @Transactional
    public TallerAdminResponseDTO actualizar(Long id, TallerUpdateRequestDTO dto) {
        Taller taller = buscarTaller(id);

        String cifNormalizado = tallerAdminMapper.normalizarCif(dto.cif());
        tallerRepository.findByCif(cifNormalizado)
                .filter(existente -> !existente.getId().equals(id))
                .ifPresent(existente -> {
                    throw new IllegalArgumentException("Ya existe otro taller con el CIF: " + cifNormalizado);
                });

        String slugNormalizado = tallerAdminMapper.normalizarSlug(dto.slug());
        if (slugNormalizado.isBlank()) {
            throw new IllegalArgumentException("El slug no es válido");
        }
        tallerRepository.findBySlug(slugNormalizado)
                .filter(existente -> !existente.getId().equals(id))
                .ifPresent(existente -> {
                    throw new IllegalArgumentException("Ya existe otro taller con el slug: " + slugNormalizado);
                });

        tallerAdminMapper.actualizarEntidad(taller, dto);
        Taller tallerActualizado = tallerRepository.save(taller);
        return tallerAdminMapper.toResponseDTO(tallerActualizado);
    }

    /**
     * Conmuta el estado operativo del taller (activo / inactivo) sin borrar históricos.
     */
    @Transactional
    public TallerAdminResponseDTO cambiarEstado(Long id, boolean activo) {
        Taller taller = buscarTaller(id);
        taller.setActivo(activo);
        Taller tallerActualizado = tallerRepository.save(taller);
        return tallerAdminMapper.toResponseDTO(tallerActualizado);
    }

    /**
     * Aplica baja lógica desactivando el taller para preservar citas, órdenes y auditoría.
     */
    @Transactional
    public void desactivarParaBaja(Long id) {
        Taller taller = buscarTaller(id);
        taller.setActivo(false);
        tallerRepository.save(taller);
    }

    private Taller buscarTaller(Long id) {
        return tallerRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Taller no encontrado con id: " + id));
    }
}