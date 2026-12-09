package com.bda.domain;

import java.util.ArrayList;
import java.util.List;

import com.bda.enums.TipoArtista;

public class Artista {

    private String id;
    private String nombre;
    private String imagen;
    private String genero;
    private TipoArtista tipo;
    private List<Integrante> integrantes = new ArrayList<>();

    public Artista() {
    }

    public Artista(String nombre, String imagen,
            String genero, TipoArtista tipo) {
        this.nombre = nombre;
        this.imagen = imagen;
        this.genero = genero;
        this.tipo = tipo;
    }

    public List<Integrante> getIntegrantesActivos() {
        return integrantes.stream().filter(Integrante::estaActivo).toList();
    }

    public List<Integrante> getIntegrantesInactivos() {
        return integrantes.stream().filter(integrante -> !integrante.estaActivo()).toList();
    }

    public List<Integrante> getIntegrantes(boolean incluirInactivos) {
        return incluirInactivos ? List.copyOf(integrantes) : getIntegrantesActivos();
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

    public String getImagen() {
        return imagen;
    }

    public void setImagen(String imagen) {
        this.imagen = imagen;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public TipoArtista getTipo() {
        return tipo;
    }

    public void setTipo(TipoArtista tipo) {
        this.tipo = tipo;
    }

    public List<Integrante> getIntegrantes() {
        return integrantes;
    }

    public void setIntegrantes(List<Integrante> integrantes) {
        this.integrantes = integrantes != null ? integrantes : new ArrayList<>();
    }
}
