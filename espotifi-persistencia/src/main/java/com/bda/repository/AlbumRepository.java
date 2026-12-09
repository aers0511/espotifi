package com.bda.repository;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.List;

import org.bson.BsonRegularExpression;
import org.bson.Document;
import org.bson.conversions.Bson;
import org.bson.types.ObjectId;

import com.bda.config.MongoConfig;
import com.bda.domain.Album;
import com.bda.mapper.AlbumMapper;
import com.bda.mapper.CancionMapper;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;

public class AlbumRepository {

    private final MongoCollection<Document> collection;

    public AlbumRepository() {
        this(MongoConfig.getDatabase());
    }

    public AlbumRepository(MongoDatabase database) {
        this.collection = database.getCollection("albumes");
    }

    public void guardar(Album album) {
        Document documento = AlbumMapper.aDocumento(album);
        collection.insertOne(documento);
        album.setId(documento.getObjectId("_id").toString());
    }

    public Album buscarPorId(String id) {
        return AlbumMapper.aObjeto(collection.find(
                Filters.eq("_id", new ObjectId(id))).first());
    }

    public Album buscarPorId(String id, Collection<String> generosNoDeseados) {
        return AlbumMapper.aObjeto(collection.find(Filters.and(
                Filters.eq("_id", new ObjectId(id)),
                filtroGenerosPermitidos(generosNoDeseados))).first());
    }

    public List<Album> listarTodos(Collection<String> generosNoDeseados) {
        return buscar(filtroGenerosPermitidos(generosNoDeseados));
    }

    public List<Album> buscarPorArtista(String nombreArtista,
            Collection<String> generosNoDeseados) {
        return buscar(Filters.and(
                Filters.eq("artista.nombre", TextoRegex.contiene(nombreArtista)),
                filtroGenerosPermitidos(generosNoDeseados)));
    }

    public List<Album> buscarPorNombre(String nombre, Collection<String> generosNoDeseados) {
        return buscar(Filters.and(
                Filters.eq("nombre", TextoRegex.contiene(nombre)),
                filtroGenerosPermitidos(generosNoDeseados)));
    }

    public List<Album> buscarPorGenero(String genero, Collection<String> generosNoDeseados) {
        return buscar(Filters.and(
                Filters.eq("genero", TextoRegex.igualA(genero)),
                filtroGenerosPermitidos(generosNoDeseados)));
    }

    public List<Album> buscarPorFechaLanzamiento(Date desde, Date hasta,
            Collection<String> generosNoDeseados) {
        List<Bson> filtros = new ArrayList<>();
        filtros.add(filtroGenerosPermitidos(generosNoDeseados));
        if (desde != null) {
            filtros.add(Filters.gte("fechaLanzamiento", desde));
        }
        if (hasta != null) {
            filtros.add(Filters.lte("fechaLanzamiento", hasta));
        }
        return buscar(Filters.and(filtros));
    }

    public List<Album> buscarConFiltros(String nombre, String genero, Date desde, Date hasta,
            Collection<String> generosNoDeseados) {
        List<Bson> filtros = new ArrayList<>();
        filtros.add(filtroGenerosPermitidos(generosNoDeseados));
        if (nombre != null && !nombre.isBlank()) {
            filtros.add(Filters.eq("nombre", TextoRegex.contiene(nombre)));
        }
        if (genero != null && !genero.isBlank()) {
            filtros.add(Filters.eq("genero", TextoRegex.igualA(genero)));
        }
        if (desde != null) {
            filtros.add(Filters.gte("fechaLanzamiento", desde));
        }
        if (hasta != null) {
            filtros.add(Filters.lte("fechaLanzamiento", hasta));
        }
        return buscar(Filters.and(filtros));
    }

    public List<Album> buscarPorNombreDeCancion(String nombre,
            Collection<String> generosNoDeseados) {
        return buscar(Filters.and(
                Filters.eq(CancionMapper.CAMPO + ".nombre", TextoRegex.contiene(nombre)),
                filtroGenerosPermitidos(generosNoDeseados)));
    }

    public Album buscarPorCancionId(String cancionId,
            Collection<String> generosNoDeseados) {
        return AlbumMapper.aObjeto(collection.find(Filters.and(
                Filters.eq(CancionMapper.CAMPO + "._id", new ObjectId(cancionId)),
                filtroGenerosPermitidos(generosNoDeseados))).first());
    }

    public boolean actualizar(Album album) {
        if (album.getId() == null) {
            return false;
        }
        return collection.updateOne(Filters.eq("_id", new ObjectId(album.getId())),
                Updates.combine(
                        Updates.set("nombre", album.getNombre()),
                        Updates.set("fechaLanzamiento", album.getFechaLanzamiento()),
                        Updates.set("genero", album.getGenero()),
                        Updates.set("portada", album.getPortada()),
                        Updates.set("artista", AlbumMapper.artistaADocumento(album.getArtista()))))
                .getMatchedCount() > 0;
    }

    public boolean eliminar(String id) {
        return collection.deleteOne(Filters.eq("_id", new ObjectId(id)))
                .getDeletedCount() > 0;
    }

    private List<Album> buscar(Bson filtro) {
        List<Album> albumes = new ArrayList<>();
        collection.find(filtro).map(AlbumMapper::aObjeto).into(albumes);
        return albumes;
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
