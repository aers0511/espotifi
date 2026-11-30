package com.bda.domain;

import java.util.Date;

import com.bda.enums.TipoFavorito;

public class Favorito {

    private String id;
    private String usuarioId;
    private TipoFavorito tipoElemento;
    private String elementoId;
    private Date fechaAgregado;

    public Favorito() {
        this.fechaAgregado = new Date();
    }

    public Favorito(String usuarioId, TipoFavorito tipoElemento,
            String elementoId) {
        this.usuarioId = usuarioId;
        this.tipoElemento = tipoElemento;
        this.elementoId = elementoId;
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

    public TipoFavorito getTipoElemento() {
        return tipoElemento;
    }

    public void setTipoElemento(TipoFavorito tipoElemento) {
        this.tipoElemento = tipoElemento;
    }

    public String getElementoId() {
        return elementoId;
    }

    public void setElementoId(String elementoId) {
        this.elementoId = elementoId;
    }

    public Date getFechaAgregado() {
        return fechaAgregado;
    }

    public void setFechaAgregado(Date fechaAgregado) {
        this.fechaAgregado = fechaAgregado;
    }
}
