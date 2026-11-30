package com.bda.repository;

import java.util.ArrayList;
import java.util.List;

import org.bson.Document;
import org.bson.types.ObjectId;

import com.bda.config.MongoConfig;
import com.bda.domain.Cancion;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;

public class CancionRepository {

    private final MongoCollection<Document> collection;

    public CancionRepository() {
        this.collection = MongoConfig.getDatabase()
                .getCollection("canciones");
    }

    public void guardar(Cancion cancion) {
        Document documento = convertirADocumento(cancion);

        collection.insertOne(documento);
        cancion.setId(documento.getObjectId("_id").toString());
    }

    public Cancion buscarPorId(String id) {
        Document documento = collection.find(
                Filters.eq("_id", new ObjectId(id))
        ).first();

        return convertir(documento);
    }

    public List<Cancion> listarTodos() {
        List<Cancion> canciones = new ArrayList<>();

        for (Document documento : collection.find()) {
            canciones.add(convertir(documento));
        }

        return canciones;
    }

    public List<Cancion> buscarPorAlbum(String albumId) {
        List<Cancion> canciones = new ArrayList<>();

        for (Document documento : collection.find(
                Filters.eq("albumId", albumId))) {
            canciones.add(convertir(documento));
        }

        return canciones;
    }

    public List<Cancion> buscarPorNombre(String nombre) {
        List<Cancion> canciones = new ArrayList<>();

        for (Document documento : collection.find(
                Filters.regex("nombre", nombre, "i"))) {
            canciones.add(convertir(documento));
        }

        return canciones;
    }

    public boolean actualizar(Cancion cancion) {
        if (cancion.getId() == null) {
            return false;
        }

        return collection.replaceOne(
                Filters.eq("_id", new ObjectId(cancion.getId())),
                convertirADocumento(cancion)
        ).getModifiedCount() > 0;
    }

    public boolean eliminar(String id) {
        return collection.deleteOne(
                Filters.eq("_id", new ObjectId(id))
        ).getDeletedCount() > 0;
    }

    private Document convertirADocumento(Cancion cancion) {
        return new Document()
                .append("nombre", cancion.getNombre())
                .append("duracion", cancion.getDuracion())
                .append("numeroPista", cancion.getNumeroPista())
                .append("albumId", cancion.getAlbumId());
    }

    private Cancion convertir(Document documento) {
        if (documento == null) {
            return null;
        }

        Cancion cancion = new Cancion();

        cancion.setId(documento.getObjectId("_id").toString());
        cancion.setNombre(documento.getString("nombre"));
        cancion.setDuracion(documento.getInteger("duracion", 0));
        cancion.setNumeroPista(documento.getInteger("numeroPista", 0));
        cancion.setAlbumId(documento.getString("albumId"));

        return cancion;
    }
}
