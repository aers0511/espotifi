package com.bda.domain;

import java.util.Date;

public class Integrante {

    private String id;
    private String nombreCompleto;
    private String nombreArtisticoEnBanda;
    private String rol;
    private Date fechaIngreso;
    private Date fechaSalida;

    public Integrante() {
    }

    public Integrante(String nombreCompleto, String nombreArtisticoEnBanda,
            String rol, Date fechaIngreso) {
        this.nombreCompleto = nombreCompleto;
        this.nombreArtisticoEnBanda = nombreArtisticoEnBanda;
        this.rol = rol;
        this.fechaIngreso = fechaIngreso;
    }

    public boolean estaActivo() {
        return fechaSalida == null;
    }

    public String getNombreParaMostrar() {
        return nombreArtisticoEnBanda == null || nombreArtisticoEnBanda.isBlank()
                ? nombreCompleto : nombreArtisticoEnBanda;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public String getNombreArtisticoEnBanda() {
        return nombreArtisticoEnBanda;
    }

    public void setNombreArtisticoEnBanda(String nombreArtisticoEnBanda) {
        this.nombreArtisticoEnBanda = nombreArtisticoEnBanda;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public Date getFechaIngreso() {
        return fechaIngreso;
    }

    public void setFechaIngreso(Date fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    public Date getFechaSalida() {
        return fechaSalida;
    }

    public void setFechaSalida(Date fechaSalida) {
        this.fechaSalida = fechaSalida;
    }
}
