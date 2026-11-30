package com.bda.domain;

import java.util.Date;

public class GeneroNoDeseado {

    private String id;
    private String usuarioId;
    private String genero;
    private Date fechaAgregado;

    public GeneroNoDeseado() {
        this.fechaAgregado = new Date();
    }

    public GeneroNoDeseado(String usuarioId, String genero) {
        this.usuarioId = usuarioId;
        this.genero = genero;
        this.fechaAgregado = new Date();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(String usuarioId) {
        this.usuarioId = usuarioId;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public Date getFechaAgregado() {
        return fechaAgregado;
    }

    public void setFechaAgregado(Date fechaAgregado) {
        this.fechaAgregado = fechaAgregado;
    }
}
