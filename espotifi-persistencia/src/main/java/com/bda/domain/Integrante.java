package com.bda.domain;

import java.util.Date;

public class Integrante {

    private String id;
    private String personaId;
    private String artistaId;
    private String rol;
    private Date fechaIngreso;
    private Date fechaSalida;
    private boolean activo;

    public Integrante() {
        this.activo = true;
    }

    public Integrante(String personaId, String artistaId,
            String rol, Date fechaIngreso) {
        this.personaId = personaId;
        this.artistaId = artistaId;
        this.rol = rol;
        this.fechaIngreso = fechaIngreso;
        this.activo = true;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getPersonaId() {
        return personaId;
    }

    public void setPersonaId(String personaId) {
        this.personaId = personaId;
    }

    public String getArtistaId() {
        return artistaId;
    }

    public void setArtistaId(String artistaId) {
        this.artistaId = artistaId;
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

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }
}
