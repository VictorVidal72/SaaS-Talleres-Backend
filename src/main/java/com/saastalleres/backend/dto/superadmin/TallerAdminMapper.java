package com.saastalleres.backend.dto.superadmin;

import com.saastalleres.backend.domain.entity.Taller;
import org.springframework.stereotype.Component;

import java.text.Normalizer;
import java.time.LocalTime;
import java.util.Locale;

/**
 * Componente de mapeo entre la entidad Taller y los DTOs
 * de administración para la consola de SuperAdmin.
 */
@Component
public class TallerAdminMapper {

    public Taller toEntity(TallerCreateRequestDTO dto) {
        String slugBase = (dto.slug() != null && !dto.slug().isBlank())
                ? dto.slug()
                : dto.nombreComercial();

        return Taller.builder()
                .nombreComercial(dto.nombreComercial().trim())
                .cif(normalizarCif(dto.cif()))
                .slug(normalizarSlug(slugBase))
                .telefono(dto.telefono().trim())
                .email(dto.email().trim().toLowerCase(Locale.ROOT))
                .direccion(dto.direccion().trim())
                .ciudad((dto.ciudad() != null && !dto.ciudad().isBlank())
                        ? dto.ciudad().trim()
                        : "Sanlúcar de Barrameda")
                .horario(dto.horario())
                .horaAperturaManana(valorOpcional(dto.horaAperturaManana(), LocalTime.of(8, 30)))
                .horaCierreManana(valorOpcional(dto.horaCierreManana(), LocalTime.of(13, 30)))
                .horaAperturaTarde(valorOpcional(dto.horaAperturaTarde(), LocalTime.of(15, 30)))
                .horaCierreTarde(valorOpcional(dto.horaCierreTarde(), LocalTime.of(19, 30)))
                .activo(true)
                .build();
    }

    public void actualizarEntidad(Taller taller, TallerUpdateRequestDTO dto) {
        taller.setNombreComercial(dto.nombreComercial().trim());
        taller.setCif(normalizarCif(dto.cif()));
        taller.setSlug(normalizarSlug(dto.slug()));
        taller.setTelefono(dto.telefono().trim());
        taller.setEmail(dto.email().trim().toLowerCase(Locale.ROOT));
        taller.setDireccion(dto.direccion().trim());
        taller.setCiudad(dto.ciudad().trim());
        taller.setHorario(dto.horario());
        taller.setHoraAperturaManana(valorOpcional(dto.horaAperturaManana(), taller.getHoraAperturaManana()));
        taller.setHoraCierreManana(valorOpcional(dto.horaCierreManana(), taller.getHoraCierreManana()));
        taller.setHoraAperturaTarde(valorOpcional(dto.horaAperturaTarde(), taller.getHoraAperturaTarde()));
        taller.setHoraCierreTarde(valorOpcional(dto.horaCierreTarde(), taller.getHoraCierreTarde()));
    }

    public TallerAdminResponseDTO toResponseDTO(Taller t) {
        return new TallerAdminResponseDTO(
                t.getId(),
                t.getNombreComercial(),
                t.getCif(),
                t.getSlug(),
                t.getTelefono(),
                t.getEmail(),
                t.getDireccion(),
                t.getCiudad(),
                t.getHorario(),
                t.getHoraAperturaManana(),
                t.getHoraCierreManana(),
                t.getHoraAperturaTarde(),
                t.getHoraCierreTarde(),
                t.getActivo(),
                t.getCreadoEn()
        );
    }

    public String normalizarCif(String cif) {
        return cif.trim().toUpperCase(Locale.ROOT);
    }

    public String normalizarSlug(String texto) {
        String sinAcentos = Normalizer.normalize(texto, Normalizer.Form.NFD)
                .replaceAll("\\p{InCombiningDiacriticalMarks}+", "");
        return sinAcentos.toLowerCase(Locale.ROOT)
                .replaceAll("[^a-z0-9]+", "-")
                .replaceAll("^-|-$", "");
    }

    private <T> T valorOpcional(T valor, T porDefecto) {
        return valor != null ? valor : porDefecto;
    }
}