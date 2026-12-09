package com.bda.service;

import java.util.List;

import com.bda.domain.Artista;
import com.bda.domain.Integrante;
import com.bda.dto.ArtistaDTO;
import com.bda.enums.TipoArtista;
import com.bda.repository.ArtistaRepository;
import com.bda.repository.IntegranteRepository;
import com.bda.validation.Validaciones;

public class ArtistaService {

    private final ArtistaRepository artistas;
    private final IntegranteRepository integrantes;
    private final GeneroService generos;

    public ArtistaService() {
        this(new ArtistaRepository(), new IntegranteRepository(), new GeneroService());
    }

    public ArtistaService(ArtistaRepository artistas, IntegranteRepository integrantes, GeneroService generos) {
        this.artistas = java.util.Objects.requireNonNull(artistas);
        this.integrantes = java.util.Objects.requireNonNull(integrantes);
        this.generos = java.util.Objects.requireNonNull(generos);
    }

    public Artista registrar(Artista artista) {
        validar(artista);
        if (artista.getTipo() == TipoArtista.SOLISTA && !artista.getIntegrantes().isEmpty()) {
            throw new IllegalArgumentException("Un solista no debe registrar integrantes de banda.");
        }
        artistas.guardar(artista);
        return artista;
    }

    public ArtistaDTO obtenerDTO(String id, boolean incluirInactivos) {
        return ArtistaDTO.desde(obtener(id), incluirInactivos);
    }

    public List<ArtistaDTO> listarDTO(String usuarioId) {
        return listar(usuarioId).stream().map(a -> ArtistaDTO.desde(a, false)).toList();
    }

    public Artista obtener(String id) {
        Validaciones.idMongo(id);
        return artistas.buscarPorId(id);
    }

    public List<Artista> listar(String usuarioId) {
        return artistas.listar(generos.obtenerNombresRestringidos(usuarioId));
    }

    public List<Artista> buscar(String usuarioId, String nombre, String genero, TipoArtista tipo) {
        return artistas.buscarConFiltros(nombre, genero, tipo, generos.obtenerNombresRestringidos(usuarioId));
    }

    public List<ArtistaDTO> buscarDTO(String usuarioId, String nombre, String genero, TipoArtista tipo, boolean incluirInactivos) {
        return buscar(usuarioId, nombre, genero, tipo).stream()
                .map(a -> ArtistaDTO.desde(a, incluirInactivos)).toList();
    }

    public boolean actualizar(Artista artista) {
        validar(artista);
        Validaciones.idMongo(artista.getId());
        return artistas.actualizar(artista);
    }

    public boolean eliminar(String id) {
        Validaciones.idMongo(id);
        return artistas.eliminar(id);
    }

    public boolean agregarIntegrante(String artistaId, Integrante integrante) {
        Validaciones.idMongo(artistaId);
        validarIntegrante(integrante);
        Artista artista = artistas.buscarPorId(artistaId);
        if (artista == null || artista.getTipo() != TipoArtista.BANDA) {
            throw new IllegalArgumentException("Solo se pueden agregar integrantes a una banda.");
        }
        if (integrante.getFechaSalida() != null) {
            throw new IllegalArgumentException("Un integrante nuevo no puede tener fecha de salida.");
        }
        return integrantes.agregar(artistaId, integrante);
    }

    public boolean actualizarIntegrante(String artistaId, Integrante integrante) {
        Validaciones.idMongo(artistaId);
        validarIntegrante(integrante);
        Validaciones.idMongo(integrante.getId());
        if (integrante.getFechaSalida() != null) {
            throw new IllegalArgumentException("Solo se pueden editar integrantes activos.");
        }
        Artista artista = artistas.buscarPorId(artistaId);
        if (artista == null || artista.getTipo() != TipoArtista.BANDA) {
            throw new IllegalArgumentException("No existe la banda indicada.");
        }
        return integrantes.actualizar(artistaId, integrante);
    }

    public boolean registrarSalidaIntegrante(String artistaId, String integranteId, java.util.Date fechaSalida) {
        Validaciones.idMongo(artistaId);
        Validaciones.idMongo(integranteId);
        Validaciones.fechaNoFutura(fechaSalida, "salida");
        if (fechaSalida == null) {
            throw new IllegalArgumentException("La fecha de salida es obligatoria.");
        }
        Artista artista = artistas.buscarPorId(artistaId);
        if (artista == null || artista.getTipo() != TipoArtista.BANDA) {
            throw new IllegalArgumentException("No existe la banda indicada.");
        }
        Integrante integrante = artista.getIntegrantes().stream()
                .filter(i -> integranteId.equals(i.getId())).findFirst()
                .orElseThrow(() -> new IllegalArgumentException("No existe el integrante indicado."));
        if (integrante.getFechaSalida() != null) {
            throw new IllegalArgumentException("El integrante ya está inactivo.");
        }
        if (fechaSalida.before(integrante.getFechaIngreso())) {
            throw new IllegalArgumentException("La fecha de salida no puede ser anterior al ingreso.");
        }
        return integrantes.registrarSalida(artistaId, integranteId, fechaSalida);
    }

    public List<Integrante> obtenerIntegrantes(String artistaId, boolean incluirInactivos) {
        Artista artista = obtener(artistaId);
        if (artista == null) {
            return List.of();

        }
        return artista.getIntegrantes(incluirInactivos);
    }

    private void validar(Artista a) {
        if (a == null) {
            throw new IllegalArgumentException("El artista es obligatorio.");
        }
        Validaciones.longitud(a.getNombre(), "nombre del artista", 1, 100);
        Validaciones.requerido(a.getGenero(), "género");
        if (a.getTipo() == null) {
            throw new IllegalArgumentException("Debe indicar si es solista o banda.");
        }
        if (a.getIntegrantes() == null) {
            throw new IllegalArgumentException("La lista de integrantes no puede ser nula.");
        }
        if (a.getTipo() == TipoArtista.SOLISTA && !a.getIntegrantes().isEmpty()) {
            throw new IllegalArgumentException("Un solista no debe registrar integrantes de banda.");
        }
        if (a.getTipo() == TipoArtista.BANDA && a.getIntegrantes().isEmpty()) {
            throw new IllegalArgumentException("Una banda debe tener al menos un integrante.");
        }
        if (a.getTipo() == TipoArtista.BANDA) {
            for (Integrante integrante : a.getIntegrantes()) {
                validarIntegrante(integrante);
            }
        }
    }

    private void validarIntegrante(Integrante i) {
        if (i == null) {
            throw new IllegalArgumentException("El integrante es obligatorio.");
        }
        Validaciones.requerido(i.getNombreCompleto(), "nombre completo");
        Validaciones.requerido(i.getRol(), "rol");
        if (i.getFechaIngreso() == null) {
            throw new IllegalArgumentException("La fecha de ingreso es obligatoria.");
        }
        Validaciones.fechaNoFutura(i.getFechaIngreso(), "ingreso");
        if (i.getFechaSalida() != null) {
            Validaciones.fechaNoFutura(i.getFechaSalida(), "salida");
            if (i.getFechaSalida().before(i.getFechaIngreso())) {
                throw new IllegalArgumentException("La fecha de salida no puede ser anterior al ingreso.");
            }
        }
    }
}
