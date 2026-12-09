package com.bda.dto;

import java.util.List;

public record ResultadoBusquedaDTO(
        List<ArtistaDTO> artistas,
        List<AlbumDTO> albumes,
        List<CancionDTO> canciones) {

    public ResultadoBusquedaDTO {
        artistas = artistas == null ? List.of() : List.copyOf(artistas);
        albumes = albumes == null ? List.of() : List.copyOf(albumes);
        canciones = canciones == null ? List.of() : List.copyOf(canciones);
    }

    public int totalResultados() {
        return artistas.size() + albumes.size() + canciones.size();
    }
}
