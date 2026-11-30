package com.bda.domain;

public class Cancion {

    private String id;
    private String nombre;
    private int duracion;
    private int numeroPista;
    private String albumId;

    public Cancion() {
    }

    public Cancion(String nombre, int duracion,
            int numeroPista, String albumId) {
        this.nombre = nombre;
        this.duracion = duracion;
        this.numeroPista = numeroPista;
        this.albumId = albumId;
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

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    public int getNumeroPista() {
        return numeroPista;
    }

    public void setNumeroPista(int numeroPista) {
        this.numeroPista = numeroPista;
    }

    public String getAlbumId() {
        return albumId;
    }

    public void setAlbumId(String albumId) {
        this.albumId = albumId;
    }
}
