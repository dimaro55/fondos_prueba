package com.btg.fondos_prueba.persistence.entity;


import com.btg.fondos_prueba.domain.enums.TypeTransaction;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Document(collection = "transacciones")
public class TransaccionMongoEntity {
    @Id
    private String id;

    private String vinculacionId;
    private String fondoId;
    private String clienteId;
    private TypeTransaction tipo;
    private long monto;
    private String metodoNotificacion;
    private Instant fecha;

    public TransaccionMongoEntity() {
    }
    public TransaccionMongoEntity(String id, String vinculacionId, String fondoId, String clienteId, TypeTransaction tipo, long monto, String metodoNotificacion, Instant fecha) {
        this.id = id;
        this.vinculacionId = vinculacionId;
        this.fondoId = fondoId;
        this.clienteId = clienteId;
        this.tipo = tipo;
        this.monto = monto;
        this.metodoNotificacion = metodoNotificacion;
        this.fecha = fecha;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getVinculacionId() {
        return vinculacionId;
    }

    public void setVinculacionId(String vinculacionId) {
        this.vinculacionId = vinculacionId;
    }

    public String getFondoId() {
        return fondoId;
    }

    public void setFondoId(String fondoId) {
        this.fondoId = fondoId;
    }

    public String getClienteId() {
        return clienteId;
    }

    public void setClienteId(String clienteId) {
        this.clienteId = clienteId;
    }

    public TypeTransaction getTipo() {
        return tipo;
    }

    public void setTipo(TypeTransaction tipo) {
        this.tipo = tipo;
    }

    public long getMonto() {
        return monto;
    }

    public void setMonto(long monto) {
        this.monto = monto;
    }

    public String getMetodoNotificacion() {
        return metodoNotificacion;
    }

    public void setMetodoNotificacion(String metodoNotificacion) {
        this.metodoNotificacion = metodoNotificacion;
    }

    public Instant getFecha() {
        return fecha;
    }

    public void setFecha(Instant fecha) {
        this.fecha = fecha;
    }
}
