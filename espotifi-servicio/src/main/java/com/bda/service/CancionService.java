package com.bda.service;

import java.util.List;
import java.util.Objects;

import com.bda.domain.Album;
import com.bda.domain.Cancion;
import com.bda.dto.CancionDTO;
import com.bda.repository.AlbumRepository;
import com.bda.repository.CancionRepository;
import com.bda.validation.Validaciones;

public class CancionService {

    private final CancionRepository canciones;
    private final AlbumRepository albumes;
    private final GeneroService generos;

    public CancionService() {
        this(new CancionRepository(), new AlbumRepository(), new GeneroService());
    }

    public CancionService(CancionRepository canciones, AlbumRepository albumes, GeneroService generos) {
        this.canciones = Objects.requireNonNull(canciones);
        this.albumes = Objects.requireNonNull(albumes);
        this.generos = Objects.requireNonNull(generos);
    }

    public boolean agregar(String albumId, Cancion cancion) {
        Validaciones.idMongo(albumId);
        validar(cancion);
        Album album = albumes.buscarPorId(albumId);
        if (album == null) {
            throw new IllegalArgumentException("No existe el álbum.");
        }
        boolean pistaOcupada = album.getCanciones().stream()
                .anyMatch(c -> c.getNumeroPista() == cancion.getNumeroPista());
        if (pistaOcupada) {
            throw new IllegalArgumentException("Ese número de pista ya está ocupado en el álbum.");
        }
        cancion.setAlbumNombre(album.getNombre());
        cancion.setArtistaNombre(album.getArtista() == null ? null : album.getArtista().getNombre());
        cancion.setGenero(album.getGenero());
        cancion.setPortada(album.getPortada());
        return canciones.agregar(albumId, cancion);
    }

    public Cancion obtener(String cancionId, String usuarioId) {
        Validaciones.idMongo(cancionId);
        return canciones.buscarPorId(cancionId, generos.obtenerNombresRestringidos(usuarioId));
    }

    public CancionDTO obtenerDTO(String cancionId, String usuarioId) {
        return CancionDTO.desde(obtener(cancionId, usuarioId));
    }

    public List<Cancion> buscar(String usuarioId, String nombre) {
        return canciones.buscarPorNombre(Validaciones.requerido(nombre, "canción"), generos.obtenerNombresRestringidos(usuarioId));
    }

    public List<CancionDTO> buscarDTO(String usuarioId, String nombre) {
        return buscar(usuarioId, nombre).stream().map(CancionDTO::desde).toList();
    }

    public List<Cancion> buscarPorGenero(String usuarioId, String genero) {
        return canciones.buscarPorGenero(Validaciones.requerido(genero, "género"), generos.obtenerNombresRestringidos(usuarioId));
    }

    public List<CancionDTO> buscarPorGeneroDTO(String usuarioId, String genero) {
        return buscarPorGenero(usuarioId, genero).stream().map(CancionDTO::desde).toList();
    }

    public List<Cancion> buscarPorArtista(String usuarioId, String artista) {
        return canciones.buscarPorArtista(Validaciones.requerido(artista, "artista"), generos.obtenerNombresRestringidos(usuarioId));
    }

    public List<Cancion> listarPorAlbum(String usuarioId, String albumId) {
        Validaciones.idMongo(albumId);
        return canciones.buscarPorAlbum(albumId, generos.obtenerNombresRestringidos(usuarioId));
    }

    public boolean actualizar(String albumId, Cancion cancion) {
        Validaciones.idMongo(albumId);
        if (cancion == null) {
            throw new IllegalArgumentException("La canción es obligatoria.");
        }
        Validaciones.idMongo(cancion.getId());
        validar(cancion);
        Album album = albumes.buscarPorId(albumId);
        if (album == null) {
            throw new IllegalArgumentException("No existe el álbum.");
        }
        boolean pistaDuplicada = album.getCanciones().stream()
                .anyMatch(c -> !cancion.getId().equals(c.getId()) && c.getNumeroPista() == cancion.getNumeroPista());
        if (pistaDuplicada) {
            throw new IllegalArgumentException("Ese número de pista ya está ocupado en el álbum.");
        }
        cancion.setAlbumNombre(album.getNombre());
        cancion.setArtistaNombre(album.getArtista() == null ? null : album.getArtista().getNombre());
        cancion.setGenero(album.getGenero());
        cancion.setPortada(album.getPortada());
        return canciones.actualizar(albumId, cancion);
    }

    public boolean eliminar(String albumId, String cancionId) {
        Validaciones.idMongo(albumId);
        Validaciones.idMongo(cancionId);
        return canciones.eliminar(albumId, cancionId);
    }

    private void validar(Cancion c) {
        if (c == null) {
            throw new IllegalArgumentException("La canción es obligatoria.");
        }
        Validaciones.longitud(c.getNombre(), "nombre de canción", 1, 120);
        if (c.getDuracion() <= 0) {
            throw new IllegalArgumentException("La duración debe ser mayor que cero.");
        }
        if (c.getNumeroPista() <= 0) {
            throw new IllegalArgumentException("El número de pista debe ser mayor que cero.");
        }
    }
}
