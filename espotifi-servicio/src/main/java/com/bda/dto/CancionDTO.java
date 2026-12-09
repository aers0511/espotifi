package com.bda.dto;

import com.bda.domain.Cancion;

public record CancionDTO(String id, String nombre, int duracion, int numeroPista,
        String albumNombre, String artistaNombre, String genero, String portada) {

    public static CancionDTO desde(Cancion cancion) {
        if (cancion == null) {
            return null;
        }
        return new CancionDTO(cancion.getId(), cancion.getNombre(), cancion.getDuracion(),
                cancion.getNumeroPista(), cancion.getAlbumNombre(), cancion.getArtistaNombre(),
                cancion.getGenero(), cancion.getPortada());
    }
}
