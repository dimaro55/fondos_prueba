package com.btg.fondos_prueba.persistence.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Document(collection = "registro_notificaciones")
@AllArgsConstructor
@Getter
@Setter
public class RegistroNotificacionMongoEntity {
    @Id
    private String id;
    private String transaccionId;
    private String tipo;
    private String destinatario;
    private String mensaje;
    private String estado;
    private Instant fecha;
}
