package com.bda.domain;

import com.bda.enums.TipoArtista;

public class ArtistaResumen {

    private String nombre;
    private TipoArtista tipo;
    private String genero;
    private String imagen;

    public ArtistaResumen() {
    }

    public ArtistaResumen(String nombre, TipoArtista tipo,
            String genero, String imagen) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.genero = genero;
        this.imagen = imagen;
    }

    public static ArtistaResumen de(Artista artista) {
        if (artista == null) {
            return null;
        }
        return new ArtistaResumen(artista.getNombre(), artista.getTipo(),
                artista.getGenero(), artista.getImagen());
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public TipoArtista getTipo() {
        return tipo;
    }

    public void setTipo(TipoArtista tipo) {
        this.tipo = tipo;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getImagen() {
        return imagen;
    }

    public void setImagen(String imagen) {
        this.imagen = imagen;
    }
}
