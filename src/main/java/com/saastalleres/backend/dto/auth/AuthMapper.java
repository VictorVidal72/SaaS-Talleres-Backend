package com.saastalleres.backend.dto.auth;

import com.saastalleres.backend.domain.entity.Usuario;
import org.springframework.stereotype.Component;

/**
 * Mapper encargado de transformar la entidad {@link Usuario} y su token JWT
 * en un {@link AuthResponseDTO} seguro ante usuarios sin taller asignado (p. ej. SUPERADMIN).
 */
@Component
public class AuthMapper {

    public AuthResponseDTO toResponse(Usuario usuario, String jwtToken) {
        Long tallerId = usuario.getTaller() != null ? usuario.getTaller().getId() : null;

        return new AuthResponseDTO(
                jwtToken,
                usuario.getId(),
                tallerId,
                usuario.getEmail(),
                usuario.getNombre(),
                usuario.getRol()
        );
    }
}