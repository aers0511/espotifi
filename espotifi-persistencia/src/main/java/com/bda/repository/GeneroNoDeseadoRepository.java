package com.bda.repository;

import java.util.ArrayList;
import java.util.List;

import org.bson.Document;

import com.bda.config.MongoConfig;
import com.bda.domain.GeneroNoDeseado;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;

public class GeneroNoDeseadoRepository {

    private final MongoCollection<Document> collection;

    public GeneroNoDeseadoRepository() {
        this.collection = MongoConfig.getDatabase()
                .getCollection("generosNoDeseados");
    }

    public void guardar(GeneroNoDeseado genero) {
        Document documento = convertirADocumento(genero);

        collection.insertOne(documento);
        genero.setId(documento.getObjectId("_id").toString());
    }

    public List<GeneroNoDeseado> buscarPorUsuario(String usuarioId) {
        List<GeneroNoDeseado> generos = new ArrayList<>();

        for (Document documento : collection.find(
                Filters.eq("usuarioId", usuarioId))) {
            generos.add(convertir(documento));
        }

        return generos;
    }

    public boolean existe(String usuarioId, String genero) {
        return collection.find(
                Filters.and(
                        Filters.eq("usuarioId", usuarioId),
                        Filters.regex("genero", "^" + java.util.regex.Pattern.quote(genero) + "$", "i")
                )
        ).first() != null;
    }

    public boolean eliminar(String usuarioId, String genero) {
        return collection.deleteOne(
                Filters.and(
                        Filters.eq("usuarioId", usuarioId),
                        Filters.regex("genero", "^" + java.util.regex.Pattern.quote(genero) + "$", "i")
                )
        ).getDeletedCount() > 0;
    }

    private Document convertirADocumento(GeneroNoDeseado genero) {
        return new Document()
                .append("usuarioId", genero.getUsuarioId())
                .append("genero", genero.getGenero())
                .append("fechaAgregado", genero.getFechaAgregado());
    }

    private GeneroNoDeseado convertir(Document documento) {
        if (documento == null) {
            return null;
        }

        GeneroNoDeseado genero = new GeneroNoDeseado();

        genero.setId(documento.getObjectId("_id").toString());
        genero.setUsuarioId(documento.getString("usuarioId"));
        genero.setGenero(documento.getString("genero"));
        genero.setFechaAgregado(documento.getDate("fechaAgregado"));

        return genero;
    }
}
