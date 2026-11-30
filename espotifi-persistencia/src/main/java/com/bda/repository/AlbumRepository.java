package com.bda.repository;

import java.util.ArrayList;
import java.util.List;

import org.bson.Document;
import org.bson.types.ObjectId;

import com.bda.config.MongoConfig;
import com.bda.domain.Album;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;

public class AlbumRepository {

    private final MongoCollection<Document> collection;

    public AlbumRepository() {
        this.collection = MongoConfig.getDatabase()
                .getCollection("albumes");
    }

    public void guardar(Album album) {
        Document documento = convertirADocumento(album);

        collection.insertOne(documento);
        album.setId(documento.getObjectId("_id").toString());
    }

    public Album buscarPorId(String id) {
        Document documento = collection.find(
                Filters.eq("_id", new ObjectId(id))
        ).first();

        return convertir(documento);
    }

    public List<Album> listarTodos() {
        List<Album> albumes = new ArrayList<>();

        for (Document documento : collection.find()) {
            albumes.add(convertir(documento));
        }

        return albumes;
    }

    public List<Album> buscarPorArtista(String artistaId) {
        List<Album> albumes = new ArrayList<>();

        for (Document documento : collection.find(
                Filters.eq("artistaId", artistaId))) {
            albumes.add(convertir(documento));
        }

        return albumes;
    }

    public List<Album> buscarPorGenero(String genero) {
        List<Album> albumes = new ArrayList<>();

        for (Document documento : collection.find(
                Filters.eq("genero", genero))) {
            albumes.add(convertir(documento));
        }

        return albumes;
    }

    public boolean actualizar(Album album) {
        if (album.getId() == null) {
            return false;
        }

        return collection.replaceOne(
                Filters.eq("_id", new ObjectId(album.getId())),
                convertirADocumento(album)
        ).getModifiedCount() > 0;
    }

    public boolean eliminar(String id) {
        return collection.deleteOne(
                Filters.eq("_id", new ObjectId(id))
        ).getDeletedCount() > 0;
    }

    private Document convertirADocumento(Album album) {
        return new Document()
                .append("nombre", album.getNombre())
                .append("fechaLanzamiento", album.getFechaLanzamiento())
                .append("genero", album.getGenero())
                .append("portada", album.getPortada())
                .append("artistaId", album.getArtistaId());
    }

    private Album convertir(Document documento) {
        if (documento == null) {
            return null;
        }

        Album album = new Album();

        album.setId(documento.getObjectId("_id").toString());
        album.setNombre(documento.getString("nombre"));
        album.setFechaLanzamiento(documento.getDate("fechaLanzamiento"));
        album.setGenero(documento.getString("genero"));
        album.setPortada(documento.getString("portada"));
        album.setArtistaId(documento.getString("artistaId"));

        return album;
    }
}
