package com.bda.repository;

import java.util.ArrayList;
import java.util.List;

import org.bson.Document;
import org.bson.types.ObjectId;

import com.bda.config.MongoConfig;
import com.bda.domain.Favorito;
import com.bda.enums.TipoFavorito;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;

public class FavoritoRepository {

    private final MongoCollection<Document> collection;

    public FavoritoRepository() {
        this.collection = MongoConfig.getDatabase()
                .getCollection("favoritos");
    }

    public void guardar(Favorito favorito) {
        Document documento = convertirADocumento(favorito);

        collection.insertOne(documento);
        favorito.setId(documento.getObjectId("_id").toString());
    }

    public Favorito buscarPorId(String id) {
        Document documento = collection.find(
                Filters.eq("_id", new ObjectId(id))
        ).first();

        return convertir(documento);
    }

    public List<Favorito> buscarPorUsuario(String usuarioId) {
        List<Favorito> favoritos = new ArrayList<>();

        for (Document documento : collection.find(
                Filters.eq("usuarioId", usuarioId))) {
            favoritos.add(convertir(documento));
        }

        return favoritos;
    }

    public List<Favorito> buscarPorTipo(
            String usuarioId, TipoFavorito tipo) {

        List<Favorito> favoritos = new ArrayList<>();

        for (Document documento : collection.find(
                Filters.and(
                        Filters.eq("usuarioId", usuarioId),
                        Filters.eq("tipoElemento", tipo.name())
                ))) {
            favoritos.add(convertir(documento));
        }

        return favoritos;
    }

    public boolean eliminar(String usuarioId,
            TipoFavorito tipo, String elementoId) {

        return collection.deleteOne(
                Filters.and(
                        Filters.eq("usuarioId", usuarioId),
                        Filters.eq("tipoElemento", tipo.name()),
                        Filters.eq("elementoId", elementoId)
                )
        ).getDeletedCount() > 0;
    }

    public boolean existe(String usuarioId,
            TipoFavorito tipo, String elementoId) {

        return collection.find(
                Filters.and(
                        Filters.eq("usuarioId", usuarioId),
                        Filters.eq("tipoElemento", tipo.name()),
                        Filters.eq("elementoId", elementoId)
                )
        ).first() != null;
    }

    private Document convertirADocumento(Favorito favorito) {
        return new Document()
                .append("usuarioId", favorito.getUsuarioId())
                .append("tipoElemento", favorito.getTipoElemento().name())
                .append("elementoId", favorito.getElementoId())
                .append("fechaAgregado", favorito.getFechaAgregado());
    }

    private Favorito convertir(Document documento) {
        if (documento == null) {
            return null;
        }

        Favorito favorito = new Favorito();

        favorito.setId(documento.getObjectId("_id").toString());
        favorito.setUsuarioId(documento.getString("usuarioId"));
        favorito.setTipoElemento(
                TipoFavorito.valueOf(documento.getString("tipoElemento"))
        );
        favorito.setElementoId(documento.getString("elementoId"));
        favorito.setFechaAgregado(documento.getDate("fechaAgregado"));

        return favorito;
    }
}
