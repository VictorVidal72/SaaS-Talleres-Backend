package com.saastalleres.backend.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class NotificacionEmailService {

    private final JavaMailSender mailSender;

    @Value("${app.portal.base-url:http://localhost:4200}")
    private String portalBaseUrl;

    @Value("${app.mail.from:${spring.mail.username:no-reply@saastalleres.local}}")
    private String mailFrom;

    public void enviarCitaConfirmada(String emailDestino, String matricula, String tokenUuid) {
        if (emailDestino == null || emailDestino.isBlank()) {
            return;
        }

        try {
            String enlace = portalBaseUrl + "/mi-cita/" + tokenUuid;

            SimpleMailMessage mensaje = new SimpleMailMessage();
            mensaje.setFrom(mailFrom);
            mensaje.setTo(emailDestino.trim());
            mensaje.setSubject("Cita confirmada - Vehículo " + matricula);
            mensaje.setText(
                    "Tu cita para el vehículo " + matricula + " ha sido confirmada.\n\n" +
                    "Consulta el estado, seguimiento o cancelación aquí:\n" + enlace
            );

            mailSender.send(mensaje);
            log.info("Email de confirmación enviado a {} para cita {}", emailDestino, tokenUuid);
        } catch (Exception ex) {
            log.error("No se pudo enviar el email de confirmación para token {}: {}", tokenUuid, ex.getMessage());
        }
    }
}