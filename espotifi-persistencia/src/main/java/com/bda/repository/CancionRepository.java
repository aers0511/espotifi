package com.bda.repository;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import org.bson.BsonRegularExpression;
import org.bson.Document;
import org.bson.conversions.Bson;
import org.bson.types.ObjectId;

import com.bda.config.MongoConfig;
import com.bda.domain.Cancion;
import com.bda.mapper.CancionMapper;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Projections;
import com.mongodb.client.model.Updates;

public class CancionRepository {

    private static final String CAMPO = CancionMapper.CAMPO;
    private final MongoCollection<Document> albumes;

    public CancionRepository() {
        this(MongoConfig.getDatabase());
    }

    public CancionRepository(MongoDatabase database) {
        this.albumes = database.getCollection("albumes");
    }

    public boolean agregar(String albumId, Cancion cancion) {
        return albumes.updateOne(Filters.eq("_id", new ObjectId(albumId)),
                Updates.push(CAMPO, CancionMapper.aDocumento(cancion)))
                .getMatchedCount() > 0;
    }

    public Cancion buscarPorId(String cancionId) {
        ObjectId id = new ObjectId(cancionId);
        Document album = albumes.find(Filters.eq(CAMPO + "._id", id))
                .projection(Projections.fields(
                        Projections.include("nombre", "genero", "portada", "artista"),
                        Projections.elemMatch(CAMPO, Filters.eq("_id", id))))
                .first();
        if (album == null) {
            return null;
        }
        List<Cancion> canciones = CancionMapper.aObjetos(album);
        return canciones.isEmpty() ? null : canciones.get(0);
    }

    public List<Cancion> buscarPorNombre(String nombre, Collection<String> generosNoDeseados) {
        Bson filtro = Filters.and(
                Filters.eq(CAMPO + ".nombre", TextoRegex.contiene(nombre)),
                filtroGenerosPermitidos(generosNoDeseados));
        List<Cancion> resultados = new ArrayList<>();
        for (Document album : albumes.find(filtro)) {
            CancionMapper.aObjetos(album).stream()
                    .filter(c -> c.getNombre() != null
                            && c.getNombre().toLowerCase(java.util.Locale.ROOT)
                                    .contains(nombre.toLowerCase(java.util.Locale.ROOT)))
                    .forEach(resultados::add);
        }
        return resultados;
    }

    public List<Cancion> buscarPorGenero(String genero, Collection<String> generosNoDeseados) {
        Bson filtro = Filters.and(
                Filters.eq("genero", TextoRegex.igualA(genero)),
                filtroGenerosPermitidos(generosNoDeseados));
        List<Cancion> resultados = new ArrayList<>();
        for (Document album : albumes.find(filtro)) {
            resultados.addAll(CancionMapper.aObjetos(album));
        }
        return resultados;
    }

    public List<Cancion> buscarPorArtista(String nombreArtista, Collection<String> generosNoDeseados) {
        Bson filtro = Filters.and(
                Filters.eq("artista.nombre", TextoRegex.contiene(nombreArtista)),
                filtroGenerosPermitidos(generosNoDeseados));
        List<Cancion> resultados = new ArrayList<>();
        for (Document album : albumes.find(filtro)) {
            resultados.addAll(CancionMapper.aObjetos(album));
        }
        return resultados;
    }

    public Cancion buscarPorId(String cancionId, Collection<String> generosNoDeseados) {
        ObjectId id = new ObjectId(cancionId);
        Document album = albumes.find(Filters.and(
                Filters.eq(CAMPO + "._id", id), filtroGenerosPermitidos(generosNoDeseados)))
                .projection(Projections.fields(Projections.include("nombre", "genero", "portada", "artista"),
                        Projections.elemMatch(CAMPO, Filters.eq("_id", id)))).first();
        if (album == null) return null;
        return CancionMapper.aObjetos(album).stream().findFirst().orElse(null);
    }

    public List<Cancion> buscarPorAlbum(String albumId, Collection<String> generosNoDeseados) {
        Document album = albumes.find(Filters.and(
                Filters.eq("_id", new ObjectId(albumId)),
                filtroGenerosPermitidos(generosNoDeseados))).first();
        return album == null ? List.of() : CancionMapper.aObjetos(album);
    }

    public boolean actualizar(String albumId, Cancion cancion) {
        return albumes.updateOne(enAlbum(albumId, cancion.getId()),
                Updates.set(CAMPO + ".$", CancionMapper.aDocumento(cancion)))
                .getMatchedCount() > 0;
    }

    public boolean eliminar(String albumId, String cancionId) {
        return albumes.updateOne(Filters.eq("_id", new ObjectId(albumId)),
                Updates.pull(CAMPO, new Document("_id", new ObjectId(cancionId))))
                .getModifiedCount() > 0;
    }

    private Bson enAlbum(String albumId, String cancionId) {
        return Filters.and(
                Filters.eq("_id", new ObjectId(albumId)),
                Filters.eq(CAMPO + "._id", new ObjectId(cancionId)));
    }

    private Bson filtroGenerosPermitidos(Collection<String> excluidos) {
        if (excluidos == null || excluidos.isEmpty()) {
            return Filters.empty();
        }
        List<BsonRegularExpression> expresiones = excluidos.stream()
                .filter(g -> g != null && !g.isBlank())
                .map(TextoRegex::igualA).toList();
        if (expresiones.isEmpty()) {
            return Filters.empty();
        }
        return Filters.and(
                Filters.nin("genero", expresiones),
                Filters.nin("artista.genero", expresiones));
    }
}
