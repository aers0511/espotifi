package com.bda.domain;

import java.util.Date;

public class GeneroNoDeseado {

    private String genero;
    private Date fechaAgregado;

    public GeneroNoDeseado() {
        this.fechaAgregado = new Date();
    }

    public GeneroNoDeseado(String genero) {
        this.genero = genero;
        this.fechaAgregado = new Date();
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
