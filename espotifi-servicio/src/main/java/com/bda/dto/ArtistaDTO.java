package com.bda.dto;

import java.util.List;

import com.bda.domain.Artista;
import com.bda.domain.Integrante;
import com.bda.enums.TipoArtista;

public record ArtistaDTO(String id, String nombre, String imagen, String genero,
        TipoArtista tipo, List<Integrante> integrantes) {

    public ArtistaDTO {
        integrantes = integrantes == null ? List.of() : List.copyOf(integrantes);
    }

    public static ArtistaDTO desde(Artista artista, boolean incluirInactivos) {
        if (artista == null) {
            return null;
        }
        return new ArtistaDTO(artista.getId(), artista.getNombre(), artista.getImagen(),
                artista.getGenero(), artista.getTipo(), artista.getIntegrantes(incluirInactivos));
    }
}
