package com.bda.repository;

import java.util.ArrayList;
import java.util.List;

import org.bson.Document;
import org.bson.types.ObjectId;

import com.bda.config.MongoConfig;
import com.bda.domain.Integrante;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.ReplaceOptions;

public class IntegranteRepository {

    private final MongoCollection<Document> collection;

    public IntegranteRepository() {
        this.collection = MongoConfig.getDatabase()
                .getCollection("integrantes");
    }

    public void guardar(Integrante integrante) {
        Document documento = convertirADocumento(integrante);

        collection.insertOne(documento);

        integrante.setId(documento.getObjectId("_id").toString());
    }

    public Integrante buscarPorId(String id) {
        Document documento = collection.find(
                Filters.eq("_id", new ObjectId(id))
        ).first();

        return documento != null ? convertirAObjeto(documento) : null;
    }

    public List<Integrante> listar() {
        List<Integrante> integrantes = new ArrayList<>();

        for (Document documento : collection.find()) {
            integrantes.add(convertirAObjeto(documento));
        }

        return integrantes;
    }

    public List<Integrante> buscarPorArtista(String artistaId) {
        List<Integrante> integrantes = new ArrayList<>();

        for (Document documento : collection.find(
                Filters.eq("artistaId", artistaId))) {
            integrantes.add(convertirAObjeto(documento));
        }

        return integrantes;
    }

    public List<Integrante> buscarPorArtista(
            String artistaId, boolean incluirInactivos) {

        List<Integrante> integrantes = new ArrayList<>();

        for (Document documento : collection.find(
                Filters.and(
                        Filters.eq("artistaId", artistaId),
                        incluirInactivos
                                ? new Document()
                                : Filters.eq("activo", true)
                ))) {
            integrantes.add(convertirAObjeto(documento));
        }

        return integrantes;
    }

    public List<Integrante> buscarPorPersona(String personaId) {
        List<Integrante> integrantes = new ArrayList<>();

        for (Document documento : collection.find(
                Filters.eq("personaId", personaId))) {
            integrantes.add(convertirAObjeto(documento));
        }

        return integrantes;
    }

    public void actualizar(Integrante integrante) {
        collection.replaceOne(
                Filters.eq("_id", new ObjectId(integrante.getId())),
                convertirADocumento(integrante),
                new ReplaceOptions().upsert(false)
        );
    }

    public void eliminar(String id) {
        collection.deleteOne(
                Filters.eq("_id", new ObjectId(id))
        );
    }

    private Document convertirADocumento(Integrante integrante) {
        return new Document()
                .append("personaId", integrante.getPersonaId())
                .append("artistaId", integrante.getArtistaId())
                .append("rol", integrante.getRol())
                .append("fechaIngreso", integrante.getFechaIngreso())
                .append("fechaSalida", integrante.getFechaSalida())
                .append("activo", integrante.isActivo());
    }

    private Integrante convertirAObjeto(Document documento) {
        Integrante integrante = new Integrante();

        integrante.setId(documento.getObjectId("_id").toString());
        integrante.setPersonaId(documento.getString("personaId"));
        integrante.setArtistaId(documento.getString("artistaId"));
        integrante.setRol(documento.getString("rol"));
        integrante.setFechaIngreso(documento.getDate("fechaIngreso"));
        integrante.setFechaSalida(documento.getDate("fechaSalida"));

        Boolean activo = documento.getBoolean("activo");
        integrante.setActivo(activo != null && activo);

        return integrante;
    }
}
