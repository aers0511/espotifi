package com.bda.domain;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.bda.enums.TipoFavorito;

public class Favorito {

    private TipoFavorito tipoElemento;
    private String nombre;
    private String genero;

    private List<String> generosRelacionados = new ArrayList<>();
    private String imagen;
    private String artistaNombre;
    private String albumNombre;
    private Integer numeroPista;
    private Integer duracion;
    private Date fechaAgregado;

    public Favorito() {
        this.fechaAgregado = new Date();
    }

    public Favorito(TipoFavorito tipoElemento, String nombre, String genero,
            String imagen, String artistaNombre, String albumNombre,
            Integer numeroPista, Integer duracion) {
        this.tipoElemento = tipoElemento;
        this.nombre = nombre;
        this.genero = genero;
        if (genero != null && !genero.isBlank()) {
            this.generosRelacionados.add(genero);
        }
        this.imagen = imagen;
        this.artistaNombre = artistaNombre;
        this.albumNombre = albumNombre;
        this.numeroPista = numeroPista;
        this.duracion = duracion;
        this.fechaAgregado = new Date();
    }

    public static Favorito deArtista(Artista artista) {
        return new Favorito(TipoFavorito.ARTISTA, artista.getNombre(),
                artista.getGenero(), artista.getImagen(), null, null, null, null);
    }

    public static Favorito deAlbum(Album album) {
        String artista = album.getArtista() == null ? null : album.getArtista().getNombre();
        Favorito favorito = new Favorito(TipoFavorito.ALBUM, album.getNombre(),
                album.getGenero(), album.getPortada(), artista, null, null, null);
        if (album.getArtista() != null) {
            favorito.agregarGeneroRelacionado(album.getArtista().getGenero());
        }
        return favorito;
    }

    public static Favorito deCancion(Album album, Cancion cancion) {
        String artista = album.getArtista() == null ? null : album.getArtista().getNombre();
        Favorito favorito = new Favorito(TipoFavorito.CANCION, cancion.getNombre(),
                album.getGenero(), album.getPortada(), artista,
                album.getNombre(), cancion.getNumeroPista(), cancion.getDuracion());
        if (album.getArtista() != null) {
            favorito.agregarGeneroRelacionado(album.getArtista().getGenero());
        }
        return favorito;
    }

    public void agregarGeneroRelacionado(String genero) {
        if (genero != null && !genero.isBlank()
                && generosRelacionados.stream().noneMatch(g -> g.equalsIgnoreCase(genero))) {
            generosRelacionados.add(genero);
        }
    }

    public TipoFavorito getTipoElemento() {
        return tipoElemento;
    }

    public void setTipoElemento(TipoFavorito tipoElemento) {
        this.tipoElemento = tipoElemento;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
        agregarGeneroRelacionado(genero);
    }

    public List<String> getGenerosRelacionados() {
        return generosRelacionados;
    }

    public void setGenerosRelacionados(List<String> generosRelacionados) {
        this.generosRelacionados = generosRelacionados == null ? new ArrayList<>() : new ArrayList<>(generosRelacionados);
        agregarGeneroRelacionado(genero);
    }

    public String getImagen() {
        return imagen;
    }

    public void setImagen(String imagen) {
        this.imagen = imagen;
    }

    public String getArtistaNombre() {
        return artistaNombre;
    }

    public void setArtistaNombre(String artistaNombre) {
        this.artistaNombre = artistaNombre;
    }

    public String getAlbumNombre() {
        return albumNombre;
    }

    public void setAlbumNombre(String albumNombre) {
        this.albumNombre = albumNombre;
    }

    public Integer getNumeroPista() {
        return numeroPista;
    }

    public void setNumeroPista(Integer numeroPista) {
        this.numeroPista = numeroPista;
    }

    public Integer getDuracion() {
        return duracion;
    }

    public void setDuracion(Integer duracion) {
        this.duracion = duracion;
    }

    public Date getFechaAgregado() {
        return fechaAgregado;
    }

    public void setFechaAgregado(Date fechaAgregado) {
        this.fechaAgregado = fechaAgregado;
    }
}
