package com.bda.dto;

import java.util.Date;
import java.util.List;

import com.bda.domain.Album;
import com.bda.domain.ArtistaResumen;
import com.bda.domain.Cancion;

public record AlbumDTO(String id, String nombre, Date fechaLanzamiento, String genero,
        String portada, ArtistaResumen artista, List<Cancion> canciones) {

    public AlbumDTO {
        canciones = canciones == null ? List.of() : List.copyOf(canciones);
    }

    public static AlbumDTO desde(Album album) {
        if (album == null) {
            return null;
        }
        return new AlbumDTO(album.getId(), album.getNombre(), album.getFechaLanzamiento(),
                album.getGenero(), album.getPortada(), album.getArtista(), album.getCanciones());
    }
}
