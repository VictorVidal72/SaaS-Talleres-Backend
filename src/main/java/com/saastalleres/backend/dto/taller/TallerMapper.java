package com.saastalleres.backend.dto.taller;

import com.saastalleres.backend.domain.entity.Taller;
import org.springframework.stereotype.Component;

@Component
public class TallerMapper {

    public TallerPublicoResponseDTO toResponseDTO(Taller taller) {
        if (taller == null) return null;
        return new TallerPublicoResponseDTO(
            taller.getId(),
            taller.getNombreComercial(),
            taller.getSlug(),
            taller.getDireccion(),
            taller.getCiudad(),
            taller.getTelefono(),
            taller.getEmail(),
            taller.getHorario(),
            taller.getHoraAperturaManana(),
            taller.getHoraCierreManana(),
            taller.getHoraAperturaTarde(),
            taller.getHoraCierreTarde()
        );
    }
}