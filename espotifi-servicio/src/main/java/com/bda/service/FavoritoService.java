package com.bda.service;

import java.util.Date;
import java.util.List;

import com.bda.domain.Album;
import com.bda.domain.Artista;
import com.bda.domain.Cancion;
import com.bda.domain.Favorito;
import com.bda.enums.TipoFavorito;
import com.bda.repository.AlbumRepository;
import com.bda.repository.ArtistaRepository;
import com.bda.repository.CancionRepository;
import com.bda.repository.FavoritoRepository;
import com.bda.validation.Validaciones;

public class FavoritoService {

    private final FavoritoRepository favoritos;
    private final ArtistaRepository artistas;
    private final AlbumRepository albumes;
    private final CancionRepository canciones;
    private final GeneroService generos;

    public FavoritoService() {
        this(new FavoritoRepository(), new ArtistaRepository(), new AlbumRepository(), new CancionRepository(), new GeneroService());
    }

    public FavoritoService(FavoritoRepository f, ArtistaRepository a, AlbumRepository al, CancionRepository c, GeneroService g) {
        favoritos = f;
        artistas = a;
        albumes = al;
        canciones = c;
        generos = g;
    }

    public boolean agregarArtista(String usuarioId, String artistaId) {
        Validaciones.idMongo(usuarioId);
        Validaciones.idMongo(artistaId);
        Artista a = artistas.buscarPorId(artistaId, generos.obtenerNombresRestringidos(usuarioId));
        if (a == null) {
            throw new IllegalArgumentException("El artista no existe o pertenece a un género restringido.");

        }
        return favoritos.agregar(usuarioId, Favorito.deArtista(a));
    }

    public boolean agregarAlbum(String usuarioId, String albumId) {
        Validaciones.idMongo(usuarioId);
        Validaciones.idMongo(albumId);
        Album a = albumes.buscarPorId(albumId, generos.obtenerNombresRestringidos(usuarioId));
        if (a == null) {
            throw new IllegalArgumentException("El álbum no existe o pertenece a un género restringido.");

        }
        return favoritos.agregar(usuarioId, Favorito.deAlbum(a));
    }

    public boolean agregarCancion(String usuarioId, String cancionId) {
        Validaciones.idMongo(usuarioId);
        Validaciones.idMongo(cancionId);
        Album a = albumes.buscarPorCancionId(cancionId, generos.obtenerNombresRestringidos(usuarioId));
        if (a == null) {
            throw new IllegalArgumentException("La canción no existe o pertenece a un género restringido.");

        }
        Cancion c = a.getCanciones().stream().filter(x -> cancionId.equals(x.getId())).findFirst().orElseThrow(() -> new IllegalArgumentException("No se encontró la canción en su álbum."));
        return favoritos.agregar(usuarioId, Favorito.deCancion(a, c));
    }

    public List<Favorito> listar(String usuarioId) {
        Validaciones.idMongo(usuarioId);
        return favoritos.buscarPorUsuario(usuarioId);
    }

    public List<Favorito> buscar(String usuarioId, TipoFavorito tipo, String genero, Date desde, Date hasta) {
        Validaciones.idMongo(usuarioId);
        Validaciones.rangoFechas(desde, hasta);
        return favoritos.buscar(usuarioId, tipo, genero, desde, hasta);
    }

    public boolean eliminar(String usuarioId, Favorito favorito) {
        Validaciones.idMongo(usuarioId);
        if (favorito == null) {
            throw new IllegalArgumentException("El favorito es obligatorio.");

        }
        return favoritos.eliminar(usuarioId, favorito);
    }
}
