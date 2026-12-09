package com.bda.service;

import java.util.List;
import java.util.Objects;

import com.bda.dto.AlbumDTO;
import com.bda.dto.ArtistaDTO;
import com.bda.dto.CancionDTO;
import com.bda.dto.ResultadoBusquedaDTO;
import com.bda.enums.TipoArtista;
import com.bda.repository.AlbumRepository;
import com.bda.repository.ArtistaRepository;
import com.bda.repository.CancionRepository;
import com.bda.validation.Validaciones;

public class BusquedaService {

    private final ArtistaRepository artistas;
    private final AlbumRepository albumes;
    private final CancionRepository canciones;
    private final GeneroService generos;

    public BusquedaService() {
        this(new ArtistaRepository(), new AlbumRepository(), new CancionRepository(), new GeneroService());
    }

    public BusquedaService(ArtistaRepository artistas, AlbumRepository albumes,
            CancionRepository canciones, GeneroService generos) {
        this.artistas = Objects.requireNonNull(artistas);
        this.albumes = Objects.requireNonNull(albumes);
        this.canciones = Objects.requireNonNull(canciones);
        this.generos = Objects.requireNonNull(generos);
    }

    public ResultadoBusquedaDTO buscar(String usuarioId, String texto) {
        String termino = Validaciones.requerido(texto, "búsqueda");
        List<String> excluidos = generos.obtenerNombresRestringidos(usuarioId);
        List<ArtistaDTO> artistasEncontrados = artistas.buscarPorNombre(termino, excluidos)
                .stream().map(a -> ArtistaDTO.desde(a, false)).toList();
        List<AlbumDTO> albumesEncontrados = albumes.buscarPorNombre(termino, excluidos)
                .stream().map(AlbumDTO::desde).toList();
        List<CancionDTO> cancionesEncontradas = canciones.buscarPorNombre(termino, excluidos)
                .stream().map(CancionDTO::desde).toList();
        return new ResultadoBusquedaDTO(artistasEncontrados, albumesEncontrados, cancionesEncontradas);
    }

    public List<ArtistaDTO> buscarArtistas(String usuarioId, String nombre,
            String genero, TipoArtista tipo, boolean incluirIntegrantesInactivos) {
        return artistas.buscarConFiltros(nombre, genero, tipo,
                generos.obtenerNombresRestringidos(usuarioId)).stream()
                .map(a -> ArtistaDTO.desde(a, incluirIntegrantesInactivos)).toList();
    }

    public List<AlbumDTO> buscarAlbumes(String usuarioId, String nombre, String genero,
            java.util.Date desde, java.util.Date hasta) {
        Validaciones.rangoFechas(desde, hasta);
        return albumes.buscarConFiltros(nombre, genero, desde, hasta,
                generos.obtenerNombresRestringidos(usuarioId)).stream()
                .map(AlbumDTO::desde).toList();
    }

    public List<CancionDTO> buscarCanciones(String usuarioId, String nombre) {
        String termino = Validaciones.requerido(nombre, "canción");
        return canciones.buscarPorNombre(termino,
                generos.obtenerNombresRestringidos(usuarioId)).stream()
                .map(CancionDTO::desde).toList();
    }
}
