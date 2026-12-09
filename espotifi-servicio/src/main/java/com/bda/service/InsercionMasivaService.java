package com.bda.service;

import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;

import com.bda.domain.Album;
import com.bda.domain.Artista;
import com.bda.domain.Cancion;
import com.bda.domain.Integrante;
import com.bda.enums.TipoArtista;
import com.bda.repository.AlbumRepository;
import com.bda.repository.ArtistaRepository;
import com.bda.validation.Validaciones;

public class InsercionMasivaService {

    public static final int ARTISTAS_POR_INTEGRANTE = 30;
    private final ArtistaRepository artistas;
    private final AlbumRepository albumes;

    public InsercionMasivaService() {
        this(new ArtistaRepository(), new AlbumRepository());
    }

    public InsercionMasivaService(ArtistaRepository artistas, AlbumRepository albumes) {
        this.artistas = Objects.requireNonNull(artistas);
        this.albumes = Objects.requireNonNull(albumes);
    }

    public void insertarLoteIntegrante(List<Artista> listaArtistas, List<Album> listaAlbumes) {
        validarLote(listaArtistas, listaAlbumes);

        for (Artista artista : listaArtistas) {
            artistas.guardar(artista);
        }
        for (Album album : listaAlbumes) {
            albumes.guardar(album);
        }
    }

    public void insertarLoteEquipo(List<Artista> listaArtistas, List<Album> listaAlbumes) {
        insertarLoteIntegrante(listaArtistas, listaAlbumes);
    }

    private void validarLote(List<Artista> listaArtistas, List<Album> listaAlbumes) {
        if (listaArtistas == null || listaArtistas.size() != ARTISTAS_POR_INTEGRANTE) {
            throw new IllegalArgumentException("Cada integrante debe aportar exactamente 30 artistas.");
        }
        if (listaAlbumes == null) {
            throw new IllegalArgumentException("Debe proporcionar los álbumes del lote.");
        }

        long solistas = listaArtistas.stream().filter(Objects::nonNull)
                .filter(a -> a.getTipo() == TipoArtista.SOLISTA).count();
        long bandas = listaArtistas.stream().filter(Objects::nonNull)
                .filter(a -> a.getTipo() == TipoArtista.BANDA).count();
        if (solistas != 15 || bandas != 15) {
            throw new IllegalArgumentException("El lote debe contener 15 solistas y 15 bandas.");
        }

        Set<String> nombres = new HashSet<>();
        for (Artista artista : listaArtistas) {
            if (artista == null) {
                throw new IllegalArgumentException("El lote contiene un artista nulo.");
            }
            Validaciones.longitud(artista.getNombre(), "nombre del artista", 1, 100);
            Validaciones.requerido(artista.getGenero(), "género del artista");
            if (artista.getTipo() == null) {
                throw new IllegalArgumentException("Todos los artistas deben indicar su tipo.");
            }
            if (!nombres.add(normalizar(artista.getNombre()))) {
                throw new IllegalArgumentException("Hay nombres de artistas duplicados en el lote: " + artista.getNombre());
            }
            if (artista.getTipo() == TipoArtista.SOLISTA && !artista.getIntegrantes().isEmpty()) {
                throw new IllegalArgumentException("Un solista no debe contener integrantes de banda.");
            }
            if (artista.getTipo() == TipoArtista.BANDA) {
                validarIntegrantes(artista);
            }
        }

        Set<String> albumesPorArtista = new HashSet<>();
        for (Album album : listaAlbumes) {
            if (album == null) {
                throw new IllegalArgumentException("El lote contiene un álbum nulo.");
            }
            Validaciones.longitud(album.getNombre(), "nombre del álbum", 1, 120);
            Validaciones.requerido(album.getGenero(), "género del álbum");
            if (album.getFechaLanzamiento() == null) {
                throw new IllegalArgumentException("La fecha de lanzamiento es obligatoria.");
            }
            Validaciones.fechaNoFutura(album.getFechaLanzamiento(), "lanzamiento");
            if (album.getArtista() == null || album.getArtista().getNombre() == null) {
                throw new IllegalArgumentException("Cada álbum debe incluir el resumen de su artista.");
            }
            String artista = normalizar(album.getArtista().getNombre());
            if (!nombres.contains(artista)) {
                throw new IllegalArgumentException("El álbum " + album.getNombre() + " está asociado a un artista fuera del lote.");
            }
            if (album.getCanciones() == null || album.getCanciones().size() < 3) {
                throw new IllegalArgumentException("Cada álbum debe tener al menos 3 canciones.");
            }
            Set<Integer> pistas = new HashSet<>();
            for (Cancion cancion : album.getCanciones()) {
                if (cancion == null) {
                    throw new IllegalArgumentException("Un álbum contiene una canción nula.");
                }
                Validaciones.longitud(cancion.getNombre(), "nombre de canción", 1, 120);
                if (cancion.getDuracion() <= 0 || cancion.getNumeroPista() <= 0) {
                    throw new IllegalArgumentException("Cada canción debe tener duración y número de pista positivos.");
                }
                if (!pistas.add(cancion.getNumeroPista())) {
                    throw new IllegalArgumentException("Hay números de pista duplicados en el álbum " + album.getNombre() + ".");
                }
            }
            albumesPorArtista.add(artista);
        }
        for (String nombre : nombres) {
            long cantidad = listaAlbumes.stream()
                    .filter(a -> normalizar(a.getArtista().getNombre()).equals(nombre)).count();
            if (cantidad < 2) {
                throw new IllegalArgumentException("Cada artista debe tener al menos 2 álbumes; falta completar: " + nombre + ".");
            }
        }
    }

    private void validarIntegrantes(Artista banda) {
        if (banda.getIntegrantes() == null || banda.getIntegrantes().isEmpty()) {
            throw new IllegalArgumentException("Cada banda debe incluir integrantes.");
        }
        for (Integrante integrante : banda.getIntegrantes()) {
            if (integrante == null) {
                throw new IllegalArgumentException("Una banda contiene un integrante nulo.");
            }
            Validaciones.requerido(integrante.getNombreCompleto(), "nombre completo del integrante");
            Validaciones.requerido(integrante.getRol(), "rol del integrante");
            if (integrante.getFechaIngreso() == null) {
                throw new IllegalArgumentException("Cada integrante debe tener fecha de ingreso.");
            }
            Validaciones.fechaNoFutura(integrante.getFechaIngreso(), "ingreso");
            if (integrante.getFechaSalida() != null) {
                Validaciones.fechaNoFutura(integrante.getFechaSalida(), "salida");
                if (integrante.getFechaSalida().before(integrante.getFechaIngreso())) {
                    throw new IllegalArgumentException("La fecha de salida no puede ser anterior al ingreso.");
                }
            }
        }
    }

    private String normalizar(String texto) {
        return texto.trim().toLowerCase(Locale.ROOT);
    }
}
