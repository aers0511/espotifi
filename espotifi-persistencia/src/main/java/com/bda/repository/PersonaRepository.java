package com.bda.repository;

import java.util.ArrayList;
import java.util.List;

import org.bson.Document;
import org.bson.types.ObjectId;

import com.bda.config.MongoConfig;
import com.bda.domain.Persona;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.ReplaceOptions;

public class PersonaRepository {

    private final MongoCollection<Document> collection;

    public PersonaRepository() {
        this.collection = MongoConfig.getDatabase()
                .getCollection("personas");
    }

    public void guardar(Persona persona) {
        Document documento = convertirADocumento(persona);

        collection.insertOne(documento);

        persona.setId(documento.getObjectId("_id").toString());
    }

    public Persona buscarPorId(String id) {
        Document documento = collection.find(
                Filters.eq("_id", new ObjectId(id))
        ).first();

        return documento != null ? convertirAObjeto(documento) : null;
    }

    public List<Persona> listar() {
        List<Persona> personas = new ArrayList<>();

        for (Document documento : collection.find()) {
            personas.add(convertirAObjeto(documento));
        }

        return personas;
    }

    public List<Persona> buscarPorNombre(String nombre) {
        List<Persona> personas = new ArrayList<>();

        for (Document documento : collection.find(
                Filters.regex("nombre", nombre, "i"))) {
            personas.add(convertirAObjeto(documento));
        }

        return personas;
    }

    public void actualizar(Persona persona) {
        collection.replaceOne(
                Filters.eq("_id", new ObjectId(persona.getId())),
                convertirADocumento(persona),
                new ReplaceOptions().upsert(false)
        );
    }

    public void eliminar(String id) {
        collection.deleteOne(
                Filters.eq("_id", new ObjectId(id))
        );
    }

    private Document convertirADocumento(Persona persona) {
        return new Document()
                .append("nombre", persona.getNombre())
                .append("apellidoPaterno", persona.getApellidoPaterno())
                .append("apellidoMaterno", persona.getApellidoMaterno())
                .append("imagen", persona.getImagen());
    }

    private Persona convertirAObjeto(Document documento) {
        Persona persona = new Persona();

        persona.setId(documento.getObjectId("_id").toString());
        persona.setNombre(documento.getString("nombre"));
        persona.setApellidoPaterno(
                documento.getString("apellidoPaterno")
        );
        persona.setApellidoMaterno(
                documento.getString("apellidoMaterno")
        );
        persona.setImagen(documento.getString("imagen"));

        return persona;
    }
}
