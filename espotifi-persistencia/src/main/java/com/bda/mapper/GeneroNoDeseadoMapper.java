package com.bda.mapper;

import java.util.List;

import org.bson.Document;

import com.bda.domain.GeneroNoDeseado;

public final class GeneroNoDeseadoMapper {

    public static final String CAMPO = "generosNoDeseados";

    private GeneroNoDeseadoMapper() {
    }

    public static Document aDocumento(GeneroNoDeseado genero) {
        return new Document()
                .append("genero", genero.getGenero())
                .append("fechaAgregado", genero.getFechaAgregado());
    }

    public static List<Document> aDocumentos(List<GeneroNoDeseado> generos) {
        return generos.stream().map(GeneroNoDeseadoMapper::aDocumento).toList();
    }

    public static GeneroNoDeseado aObjeto(Document documento) {
        GeneroNoDeseado genero = new GeneroNoDeseado();

        genero.setGenero(documento.getString("genero"));
        genero.setFechaAgregado(documento.getDate("fechaAgregado"));

        return genero;
    }

    public static List<GeneroNoDeseado> aObjetos(Document usuario) {
        return usuario.getList(CAMPO, Document.class, List.of()).stream()
                .map(GeneroNoDeseadoMapper::aObjeto)
                .toList();
    }
}
