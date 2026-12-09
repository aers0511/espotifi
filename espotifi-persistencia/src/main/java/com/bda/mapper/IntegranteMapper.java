package com.bda.mapper;

import java.util.List;

import org.bson.Document;
import org.bson.types.ObjectId;

import com.bda.domain.Integrante;

public final class IntegranteMapper {

    public static final String CAMPO = "integrantes";

    private IntegranteMapper() {
    }

    public static Document aDocumento(Integrante integrante) {
        if (integrante.getId() == null) {
            integrante.setId(new ObjectId().toString());
        }
        return new Document("_id", new ObjectId(integrante.getId()))
                .append("nombreCompleto", integrante.getNombreCompleto())
                .append("nombreArtisticoEnBanda", integrante.getNombreArtisticoEnBanda())
                .append("rol", integrante.getRol())
                .append("fechaIngreso", integrante.getFechaIngreso())
                .append("fechaSalida", integrante.getFechaSalida());
    }

    public static List<Document> aDocumentos(List<Integrante> integrantes) {
        return integrantes.stream().map(IntegranteMapper::aDocumento).toList();
    }

    public static Integrante aObjeto(Document documento) {
        Integrante integrante = new Integrante();
        integrante.setId(documento.getObjectId("_id").toString());
        integrante.setNombreCompleto(documento.getString("nombreCompleto"));
        integrante.setNombreArtisticoEnBanda(documento.getString("nombreArtisticoEnBanda"));
        integrante.setRol(documento.getString("rol"));
        integrante.setFechaIngreso(documento.getDate("fechaIngreso"));
        integrante.setFechaSalida(documento.getDate("fechaSalida"));
        return integrante;
    }

    public static List<Integrante> aObjetos(Document artista) {
        return artista.getList(CAMPO, Document.class, List.of()).stream()
                .map(IntegranteMapper::aObjeto).toList();
    }
}
