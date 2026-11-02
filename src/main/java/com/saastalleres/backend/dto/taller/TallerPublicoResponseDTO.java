package com.saastalleres.backend.dto.taller;

import java.time.LocalTime;

public record TallerPublicoResponseDTO(
    Long id,
    String nombreComercial,
    String slug,
    String direccion,
    String ciudad,
    String telefono,
    String email,
    String horario,
    LocalTime horaAperturaManana,
    LocalTime horaCierreManana,
    LocalTime horaAperturaTarde,
    LocalTime horaCierreTarde
) {}