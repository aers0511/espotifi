package com.bda.repository;

import java.util.List;

import org.bson.Document;
import org.bson.conversions.Bson;
import org.bson.types.ObjectId;

import com.bda.config.MongoConfig;
import com.bda.domain.GeneroNoDeseado;
import com.bda.mapper.FavoritoMapper;
import com.bda.mapper.GeneroNoDeseadoMapper;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Projections;
import com.mongodb.client.model.Updates;

public class GeneroNoDeseadoRepository {

    private static final String CAMPO = GeneroNoDeseadoMapper.CAMPO;
    private final MongoCollection<Document> usuarios;

    public GeneroNoDeseadoRepository() {
        this(MongoConfig.getDatabase());
    }

    public GeneroNoDeseadoRepository(MongoDatabase database) {
        this.usuarios = database.getCollection("usuarios");
    }

    public boolean restringirYEliminarFavoritos(String usuarioId, GeneroNoDeseado genero) {
        Bson usuarioSinEseGenero = Filters.and(
                Filters.eq("_id", new ObjectId(usuarioId)),
                Filters.not(Filters.elemMatch(CAMPO, criterio(genero.getGenero()))));
        return usuarios.updateOne(usuarioSinEseGenero,
                Updates.combine(
                        Updates.push(CAMPO, GeneroNoDeseadoMapper.aDocumento(genero)),
                        Updates.pull(FavoritoMapper.CAMPO, Filters.or(
                                Filters.eq("genero", TextoRegex.igualA(genero.getGenero())),
                                Filters.eq("generosRelacionados", TextoRegex.igualA(genero.getGenero()))))))
                .getModifiedCount() > 0;
    }

    public boolean agregar(String usuarioId, GeneroNoDeseado genero) {
        return restringirYEliminarFavoritos(usuarioId, genero);
    }

    public List<GeneroNoDeseado> buscarPorUsuario(String usuarioId) {
        Document documento = usuarios.find(Filters.eq("_id", new ObjectId(usuarioId)))
                .projection(Projections.include(CAMPO)).first();
        return documento == null ? List.of() : GeneroNoDeseadoMapper.aObjetos(documento);
    }

    public boolean existe(String usuarioId, String genero) {
        return usuarios.countDocuments(Filters.and(
                Filters.eq("_id", new ObjectId(usuarioId)),
                Filters.elemMatch(CAMPO, criterio(genero)))) > 0;
    }

    public boolean eliminar(String usuarioId, String genero) {
        return usuarios.updateOne(Filters.eq("_id", new ObjectId(usuarioId)),
                Updates.pull(CAMPO, Filters.eq("genero", TextoRegex.igualA(genero))))
                .getModifiedCount() > 0;
    }

    public long contarFavoritosQueSeEliminaran(String usuarioId, String genero) {
        Document usuario = usuarios.find(Filters.eq("_id", new ObjectId(usuarioId)))
                .projection(Projections.include(FavoritoMapper.CAMPO)).first();
        if (usuario == null) {
            return 0;
        }
        return FavoritoMapper.aObjetos(usuario).stream()
                .filter(f -> f.getGenerosRelacionados().stream().anyMatch(g -> g.equalsIgnoreCase(genero)))
                .count();
    }

    private Document criterio(String genero) {
        return new Document("genero", TextoRegex.igualA(genero));
    }
}
