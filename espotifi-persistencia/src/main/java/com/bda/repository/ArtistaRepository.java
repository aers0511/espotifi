package com.bda.repository;

import java.util.ArrayList;
import java.util.List;

import org.bson.Document;
import org.bson.types.ObjectId;

import com.bda.config.MongoConfig;
import com.bda.domain.Artista;
import com.bda.enums.TipoArtista;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.ReplaceOptions;

public class ArtistaRepository {

    private final MongoCollection<Document> collection;

    public ArtistaRepository() {
        this.collection = MongoConfig.getDatabase()
                .getCollection("artistas");
    }

    public void guardar(Artista artista) {
        Document documento = convertirADocumento(artista);
        collection.insertOne(documento);
        artista.setId(documento.getObjectId("_id").toString());
    }

    public Artista buscarPorId(String id) {
        Document documento = collection.find(
                Filters.eq("_id", new ObjectId(id))
        ).first();

        return documento != null ? convertirAObjeto(documento) : null;
    }

    public List<Artista> listar() {
        List<Artista> artistas = new ArrayList<>();

        for (Document documento : collection.find()) {
            artistas.add(convertirAObjeto(documento));
        }

        return artistas;
    }

    public List<Artista> buscarPorNombre(String nombre) {
        List<Artista> artistas = new ArrayList<>();

        for (Document documento : collection.find(
                Filters.regex("nombre", nombre, "i"))) {
            artistas.add(convertirAObjeto(documento));
        }

        return artistas;
    }

    public List<Artista> buscarPorGenero(String genero) {
        List<Artista> artistas = new ArrayList<>();

        for (Document documento : collection.find(
                Filters.regex("genero", genero, "i"))) {
            artistas.add(convertirAObjeto(documento));
        }

        return artistas;
    }

    public List<Artista> buscarPorTipo(TipoArtista tipo) {
        List<Artista> artistas = new ArrayList<>();

        for (Document documento : collection.find(
                Filters.eq("tipo", tipo.name()))) {
            artistas.add(convertirAObjeto(documento));
        }

        return artistas;
    }

    public void actualizar(Artista artista) {
        collection.replaceOne(
                Filters.eq("_id", new ObjectId(artista.getId())),
                convertirADocumento(artista),
                new ReplaceOptions().upsert(false)
        );
    }

    public void eliminar(String id) {
        collection.deleteOne(
                Filters.eq("_id", new ObjectId(id))
        );
    }

    private Document convertirADocumento(Artista artista) {
        return new Document()
                .append("nombre", artista.getNombre())
                .append("imagen", artista.getImagen())
                .append("genero", artista.getGenero())
                .append("tipo", artista.getTipo().name());
    }

    private Artista convertirAObjeto(Document documento) {
        Artista artista = new Artista();

        artista.setId(documento.getObjectId("_id").toString());
        artista.setNombre(documento.getString("nombre"));
        artista.setImagen(documento.getString("imagen"));
        artista.setGenero(documento.getString("genero"));

        String tipo = documento.getString("tipo");

        if (tipo != null) {
            artista.setTipo(TipoArtista.valueOf(tipo));
        }

        return artista;
    }
}
