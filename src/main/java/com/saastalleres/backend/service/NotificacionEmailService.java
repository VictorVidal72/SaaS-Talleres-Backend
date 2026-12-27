package com.saastalleres.backend.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.UUID;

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

    public void enviarAutorizacionSolicitada(
            String emailDestino,
            String matricula,
            String descripcion,
            BigDecimal costeExtra,
            UUID tokenUuid
    ) {
        if (emailDestino == null || emailDestino.isBlank()) {
            return;
        }

        try {
            String enlace = portalBaseUrl + "/autorizaciones/" + tokenUuid;

            SimpleMailMessage mensaje = new SimpleMailMessage();
            mensaje.setFrom(mailFrom);
            mensaje.setTo(emailDestino.trim());
            mensaje.setSubject("Autorización requerida - Vehículo " + matricula);
            mensaje.setText(
                    "Se ha detectado un imprevisto en el vehículo " + matricula + " que requiere tu aprobación.\n\n" +
                    "Concepto: " + descripcion + "\n" +
                    "Coste extra estimado: " + costeExtra + " EUR\n\n" +
                    "Revisa, aprueba o rechaza aquí:\n" + enlace
            );

            mailSender.send(mensaje);
            log.info("Email de autorización enviado a {} para token {}", emailDestino, tokenUuid);
        } catch (Exception ex) {
            log.error("No se pudo enviar el email de autorización para token {}: {}", tokenUuid, ex.getMessage());
        }
    }

    public void enviarOrdenListaParaEntrega(String emailDestino, String matricula, UUID tokenUuid) {
        if (emailDestino == null || emailDestino.isBlank()) {
            return;
        }

        try {
            String enlace = portalBaseUrl + "/orden/" + tokenUuid;

            SimpleMailMessage mensaje = new SimpleMailMessage();
            mensaje.setFrom(mailFrom);
            mensaje.setTo(emailDestino.trim());
            mensaje.setSubject("Vehículo listo para recoger - " + matricula);
            mensaje.setText(
                    "Tu vehículo " + matricula + " ya está listo para entrega.\n\n" +
                    "Consulta el detalle aquí:\n" + enlace
            );

            mailSender.send(mensaje);
            log.info("Email de vehículo listo enviado a {} para orden {}", emailDestino, tokenUuid);
        } catch (Exception ex) {
            log.error("No se pudo enviar el email de entrega para orden {}: {}", tokenUuid, ex.getMessage());
        }
    }
}