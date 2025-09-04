package com.btg.fondos_prueba.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@AllArgsConstructor
@Getter
@Setter
public class RegisterNotificationDto {
    private String id;
    private String transaccionId;
    private String tipo;
    private String destinatario;
    private String mensaje;
    private String estado;
    private Instant fecha;
}
