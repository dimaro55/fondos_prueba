package com.btg.fondos_prueba.persistence.entity;

import com.btg.fondos_prueba.domain.enums.StateEnum;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Document(collection = "vinculaciones")
public class VinculacionMongoEntity {
    @Id
    private String id;
    private ClienteMongoEntity clienteId;
    private FondoMongoEntity fondoId;
    private String fondoCodigo;
    private long monto;
    private StateEnum estado;
    private Instant fechaApertura;
    private Instant fechaCancelacion;

    public VinculacionMongoEntity() {
    }

    public VinculacionMongoEntity(String id, ClienteMongoEntity clienteId, FondoMongoEntity fondoId, long monto, StateEnum estado, Instant fechaApertura, Instant fechaCancelacion) {
        this.id = id;
        this.clienteId = clienteId;
        this.fondoId = fondoId;
        this.monto = monto;
        this.estado = estado;
        this.fechaApertura = fechaApertura;
        this.fechaCancelacion = fechaCancelacion;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public ClienteMongoEntity getClienteId() {
        return clienteId;
    }

    public void setClienteId(ClienteMongoEntity clienteId) {
        this.clienteId = clienteId;
    }

    public FondoMongoEntity getFondoId() {
        return fondoId;
    }

    public void setFondoId(FondoMongoEntity fondoId) {
        this.fondoId = fondoId;
    }


    public long getMonto() {
        return monto;
    }

    public void setMonto(long monto) {
        this.monto = monto;
    }

    public StateEnum getEstado() {
        return estado;
    }

    public void setEstado(StateEnum estado) {
        this.estado = estado;
    }


    public Instant getFechaApertura() {
        return fechaApertura;
    }

    public void setFechaApertura(Instant fechaApertura) {
        this.fechaApertura = fechaApertura;
    }

    public Instant getFechaCancelacion() {
        return fechaCancelacion;
    }

    public void setFechaCancelacion(Instant fechaCancelacion) {
        this.fechaCancelacion = fechaCancelacion;
    }
}
