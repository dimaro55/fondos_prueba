package com.btg.fondos_prueba.persistence.entity;



import com.btg.fondos_prueba.domain.enums.CategoriaEnum;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Document(collection = "fondos")
public class FondoMongoEntity {
    @Id
    private String id;
    private String codigo;
    private String nombre;
    private long montoMinimo;
    private CategoriaEnum categoria;
    private boolean activo;
    private Instant fechaCreacion;

    public FondoMongoEntity(String id, String codigo, String nombre, long montoMinimo, CategoriaEnum categoria, boolean activo, Instant fechaCreacion) {
        this.id = id;
        this.codigo = codigo;
        this.nombre = nombre;
        this.montoMinimo = montoMinimo;
        this.categoria = categoria;
        this.activo = activo;
        this.fechaCreacion = fechaCreacion;
    }
    public FondoMongoEntity() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public long getMontoMinimo() {
        return montoMinimo;
    }

    public void setMontoMinimo(long montoMinimo) {
        this.montoMinimo = montoMinimo;
    }

    public CategoriaEnum getCategoria() {
        return categoria;
    }

    public void setCategoria(CategoriaEnum categoria) {
        this.categoria = categoria;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public Instant getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(Instant fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }
}
