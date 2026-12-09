package com.bda.repository;

import java.util.Date;

import org.bson.Document;
import org.bson.conversions.Bson;
import org.bson.types.ObjectId;

import com.bda.config.MongoConfig;
import com.bda.domain.Integrante;
import com.bda.mapper.IntegranteMapper;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;

public class IntegranteRepository {

    private static final String CAMPO = IntegranteMapper.CAMPO;

    private final MongoCollection<Document> artistas;

    public IntegranteRepository() {
        this(MongoConfig.getDatabase());
    }

    public IntegranteRepository(MongoDatabase database) {
        this.artistas = database.getCollection("artistas");
    }

    public boolean agregar(String artistaId, Integrante integrante) {
        return artistas.updateOne(
                Filters.eq("_id", new ObjectId(artistaId)),
                Updates.push(CAMPO, IntegranteMapper.aDocumento(integrante))
        ).getMatchedCount() > 0;
    }

    public boolean actualizar(String artistaId, Integrante integrante) {
        if (integrante.getFechaSalida() != null) {
            return false;
        }
        return artistas.updateOne(
                enArtistaActivo(artistaId, integrante.getId()),
                Updates.set(CAMPO + ".$", IntegranteMapper.aDocumento(integrante))
        ).getMatchedCount() > 0;
    }

    public boolean registrarSalida(String artistaId, String integranteId,
            Date fechaSalida) {
        if (fechaSalida == null) {
            return false;
        }
        return artistas.updateOne(
                enArtistaActivo(artistaId, integranteId),
                Updates.set(CAMPO + ".$.fechaSalida", fechaSalida)
        ).getMatchedCount() > 0;
    }

    private Bson enArtistaActivo(String artistaId, String integranteId) {
        return Filters.and(
                Filters.eq("_id", new ObjectId(artistaId)),
                Filters.elemMatch(CAMPO, Filters.and(
                        Filters.eq("_id", new ObjectId(integranteId)),
                        Filters.eq("fechaSalida", null))));
    }
}
