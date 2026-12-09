package com.bda.service;

import java.util.List;

import com.bda.domain.GeneroNoDeseado;
import com.bda.repository.GeneroNoDeseadoRepository;
import com.bda.validation.Validaciones;

public class GeneroService {

    private final GeneroNoDeseadoRepository generos;

    public GeneroService() {
        this(new GeneroNoDeseadoRepository());
    }

    public GeneroService(GeneroNoDeseadoRepository generos) {
        this.generos = java.util.Objects.requireNonNull(generos);
    }

    public List<GeneroNoDeseado> listar(String usuarioId) {
        Validaciones.idMongo(usuarioId);
        return generos.buscarPorUsuario(usuarioId);
    }

    public List<String> obtenerNombresRestringidos(String usuarioId) {
        Validaciones.idMongo(usuarioId);
        return listar(usuarioId).stream().map(GeneroNoDeseado::getGenero).filter(java.util.Objects::nonNull).toList();
    }

    public long contarFavoritosAEliminar(String usuarioId, String genero) {
        Validaciones.idMongo(usuarioId);
        return generos.contarFavoritosQueSeEliminaran(usuarioId, Validaciones.requerido(genero, "género"));
    }

    public boolean restringir(String usuarioId, String genero) {
        Validaciones.idMongo(usuarioId);
        String nombre = Validaciones.requerido(genero, "género");
        if (generos.existe(usuarioId, nombre)) {
            return false;

        }
        return generos.restringirYEliminarFavoritos(usuarioId, new GeneroNoDeseado(nombre));
    }

    public boolean quitarRestriccion(String usuarioId, String genero) {
        Validaciones.idMongo(usuarioId);
        return generos.eliminar(usuarioId, Validaciones.requerido(genero, "género"));
    }
}
