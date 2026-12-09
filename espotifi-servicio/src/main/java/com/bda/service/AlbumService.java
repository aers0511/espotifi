package com.bda.service;

import java.util.Date;
import java.util.List;

import com.bda.domain.Album;
import com.bda.domain.Artista;
import com.bda.domain.ArtistaResumen;
import com.bda.dto.AlbumDTO;
import com.bda.repository.AlbumRepository;
import com.bda.repository.ArtistaRepository;
import com.bda.validation.Validaciones;

public class AlbumService {

    private final AlbumRepository albumes;
    private final ArtistaRepository artistas;
    private final GeneroService generos;

    public AlbumService() {
        this(new AlbumRepository(), new ArtistaRepository(), new GeneroService());
    }

    public AlbumService(AlbumRepository albumes, ArtistaRepository artistas, GeneroService generos) {
        this.albumes = albumes;
        this.artistas = artistas;
        this.generos = generos;
    }

    public Album registrar(Album album) {
        validar(album);
        if (album.getArtista() == null) {
            throw new IllegalArgumentException("El álbum debe incluir los datos descriptivos de su artista.");

        }
        albumes.guardar(album);
        return album;
    }

    public AlbumDTO registrarDTO(Album album) {
        return AlbumDTO.desde(registrar(album));
    }

    public Album registrarParaArtista(String artistaId, Album album) {
        Validaciones.idMongo(artistaId);
        validar(album);
        Artista artista = artistas.buscarPorId(artistaId);
        if (artista == null) {
            throw new IllegalArgumentException("No existe el artista indicado.");
        }
        album.setArtista(ArtistaResumen.de(artista));
        albumes.guardar(album);
        return album;
    }

    public Album obtener(String id, String usuarioId) {
        Validaciones.idMongo(id);
        return albumes.buscarPorId(id, generos.obtenerNombresRestringidos(usuarioId));
    }

    public List<Album> listar(String usuarioId) {
        return albumes.listarTodos(generos.obtenerNombresRestringidos(usuarioId));
    }

    public AlbumDTO obtenerDTO(String id, String usuarioId) {
        return AlbumDTO.desde(obtener(id, usuarioId));
    }

    public List<AlbumDTO> listarDTO(String usuarioId) {
        return listar(usuarioId).stream().map(AlbumDTO::desde).toList();
    }

    public List<Album> buscar(String usuarioId, String nombre, String genero, Date desde, Date hasta) {
        Validaciones.rangoFechas(desde, hasta);
        return albumes.buscarConFiltros(nombre, genero, desde, hasta, generos.obtenerNombresRestringidos(usuarioId));
    }

    public List<Album> buscarPorArtista(String usuarioId, String nombreArtista) {
        return albumes.buscarPorArtista(Validaciones.requerido(nombreArtista, "artista"), generos.obtenerNombresRestringidos(usuarioId));
    }

    public boolean actualizar(Album album) {
        if (album == null) {
            throw new IllegalArgumentException("El álbum es obligatorio.");

        }
        validar(album);
        Validaciones.idMongo(album.getId());
        if (album.getArtista() == null) {
            throw new IllegalArgumentException("El álbum debe incluir los datos descriptivos de su artista.");

        }
        return albumes.actualizar(album);
    }

    public boolean eliminar(String id) {
        Validaciones.idMongo(id);
        return albumes.eliminar(id);
    }

    private void validar(Album a) {
        if (a == null) {
            throw new IllegalArgumentException("El álbum es obligatorio.");

        }
        Validaciones.longitud(a.getNombre(), "nombre del álbum", 1, 120);
        Validaciones.requerido(a.getGenero(), "género");
        if (a.getFechaLanzamiento() == null) {
            throw new IllegalArgumentException("La fecha de lanzamiento es obligatoria.");

        }
        Validaciones.fechaNoFutura(a.getFechaLanzamiento(), "lanzamiento");
    }
}
