package com.bda.domain;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Usuario {

    private String id;
    private String nombreUsuario;
    private String correo;
    private String passwordHash;
    private String imagenPerfil;
    private Date fechaRegistro;
    private List<Favorito> favoritos = new ArrayList<>();
    private List<GeneroNoDeseado> generosNoDeseados = new ArrayList<>();

    public Usuario() {
        this.fechaRegistro = new Date();
    }

    public Usuario(String nombreUsuario, String correo,
            String passwordHash, String imagenPerfil) {
        this.nombreUsuario = nombreUsuario;
        this.correo = correo;
        this.passwordHash = passwordHash;
        this.imagenPerfil = imagenPerfil;
        this.fechaRegistro = new Date();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public String getImagenPerfil() {
        return imagenPerfil;
    }

    public void setImagenPerfil(String imagenPerfil) {
        this.imagenPerfil = imagenPerfil;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public List<Favorito> getFavoritos() {
        return favoritos;
    }

    public void setFavoritos(List<Favorito> favoritos) {
        this.favoritos = favoritos != null ? favoritos : new ArrayList<>();
    }

    public List<GeneroNoDeseado> getGenerosNoDeseados() {
        return generosNoDeseados;
    }

    public void setGenerosNoDeseados(List<GeneroNoDeseado> generosNoDeseados) {
        this.generosNoDeseados = generosNoDeseados != null
                ? generosNoDeseados : new ArrayList<>();
    }
}
