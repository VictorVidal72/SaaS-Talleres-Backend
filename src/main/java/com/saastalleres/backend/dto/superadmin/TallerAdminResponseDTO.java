package com.saastalleres.backend.dto.superadmin;

import java.time.LocalTime;
import java.time.OffsetDateTime;

public record TallerAdminResponseDTO(
        Long id,
        String nombreComercial,
        String cif,
        String slug,
        String telefono,
        String email,
        String direccion,
        String ciudad,
        String horario,
        LocalTime horaAperturaManana,
        LocalTime horaCierreManana,
        LocalTime horaAperturaTarde,
        LocalTime horaCierreTarde,
        Boolean activo,
        OffsetDateTime creadoEn
) {
}

