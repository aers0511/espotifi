package com.bda.domain;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Album {

    private String id;
    private String nombre;
    private Date fechaLanzamiento;
    private String genero;
    private String portada;
    private ArtistaResumen artista;
    private List<Cancion> canciones = new ArrayList<>();

    public Album() {
    }

    public Album(String nombre, Date fechaLanzamiento, String genero,
            String portada, ArtistaResumen artista) {
        this.nombre = nombre;
        this.fechaLanzamiento = fechaLanzamiento;
        this.genero = genero;
        this.portada = portada;
        this.artista = artista;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Date getFechaLanzamiento() {
        return fechaLanzamiento;
    }

    public void setFechaLanzamiento(Date fechaLanzamiento) {
        this.fechaLanzamiento = fechaLanzamiento;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getPortada() {
        return portada;
    }

    public void setPortada(String portada) {
        this.portada = portada;
    }

    public ArtistaResumen getArtista() {
        return artista;
    }

    public void setArtista(ArtistaResumen artista) {
        this.artista = artista;
    }

    public List<Cancion> getCanciones() {
        return canciones;
    }

    public void setCanciones(List<Cancion> canciones) {
        this.canciones = canciones != null ? canciones : new ArrayList<>();
    }
}
