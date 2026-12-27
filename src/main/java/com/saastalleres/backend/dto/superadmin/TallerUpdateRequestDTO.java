package com.saastalleres.backend.dto.superadmin;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalTime;

public record TallerUpdateRequestDTO(
        @NotBlank(message = "El nombre comercial es obligatorio")
        @Size(max = 150)
        String nombreComercial,

        @NotBlank(message = "El CIF es obligatorio")
        @Size(max = 20)
        String cif,

        @NotBlank(message = "El slug es obligatorio")
        @Size(max = 100)
        String slug,

        @NotBlank(message = "El teléfono es obligatorio")
        @Size(max = 20)
        String telefono,

        @NotBlank(message = "El email es obligatorio")
        @Email(message = "El email no tiene un formato válido")
        @Size(max = 150)
        String email,

        @NotBlank(message = "La dirección es obligatoria")
        String direccion,

        @NotBlank(message = "La ciudad es obligatoria")
        @Size(max = 100)
        String ciudad,

        String horario,
        LocalTime horaAperturaManana,
        LocalTime horaCierreManana,
        LocalTime horaAperturaTarde,
        LocalTime horaCierreTarde
) {
}