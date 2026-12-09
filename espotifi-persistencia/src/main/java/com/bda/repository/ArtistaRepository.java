package com.bda.repository;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import org.bson.BsonRegularExpression;
import org.bson.Document;
import org.bson.conversions.Bson;
import org.bson.types.ObjectId;

import com.bda.config.MongoConfig;
import com.bda.domain.Artista;
import com.bda.enums.TipoArtista;
import com.bda.mapper.ArtistaMapper;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;

public class ArtistaRepository {

    private final MongoCollection<Document> collection;

    public ArtistaRepository() {
        this(MongoConfig.getDatabase());
    }

    public ArtistaRepository(MongoDatabase database) {
        this.collection = database.getCollection("artistas");
    }

    public void guardar(Artista artista) {
        Document documento = ArtistaMapper.aDocumento(artista);
        collection.insertOne(documento);
        artista.setId(documento.getObjectId("_id").toString());
    }

    public Artista buscarPorId(String id) {
        return ArtistaMapper.aObjeto(collection.find(
                Filters.eq("_id", new ObjectId(id))).first());
    }

    public Artista buscarPorId(String id, Collection<String> generosNoDeseados) {
        return ArtistaMapper.aObjeto(collection.find(Filters.and(
                Filters.eq("_id", new ObjectId(id)),
                filtroGenerosPermitidos(generosNoDeseados))).first());
    }

    public List<Artista> listar(Collection<String> generosNoDeseados) {
        return buscar(filtroGenerosPermitidos(generosNoDeseados));
    }

    public List<Artista> buscarPorNombre(String nombre, Collection<String> generosNoDeseados) {
        return buscar(Filters.and(
                Filters.eq("nombre", TextoRegex.contiene(nombre)),
                filtroGenerosPermitidos(generosNoDeseados)));
    }

    public List<Artista> buscarPorGenero(String genero, Collection<String> generosNoDeseados) {
        return buscar(Filters.and(
                Filters.eq("genero", TextoRegex.igualA(genero)),
                filtroGenerosPermitidos(generosNoDeseados)));
    }

    public List<Artista> buscarPorTipo(TipoArtista tipo, Collection<String> generosNoDeseados) {
        return buscar(Filters.and(
                Filters.eq("tipo", tipo.name()),
                filtroGenerosPermitidos(generosNoDeseados)));
    }

    public List<Artista> buscarConFiltros(String nombre, String genero, TipoArtista tipo,
            Collection<String> generosNoDeseados) {
        List<Bson> filtros = new ArrayList<>();
        filtros.add(filtroGenerosPermitidos(generosNoDeseados));
        if (nombre != null && !nombre.isBlank()) {
            filtros.add(Filters.eq("nombre", TextoRegex.contiene(nombre)));
        }
        if (genero != null && !genero.isBlank()) {
            filtros.add(Filters.eq("genero", TextoRegex.igualA(genero)));
        }
        if (tipo != null) {
            filtros.add(Filters.eq("tipo", tipo.name()));
        }
        return buscar(Filters.and(filtros));
    }

    public boolean actualizar(Artista artista) {
        if (artista.getId() == null) {
            return false;
        }
        return collection.updateOne(Filters.eq("_id", new ObjectId(artista.getId())),
                Updates.combine(
                        Updates.set("nombre", artista.getNombre()),
                        Updates.set("imagen", artista.getImagen()),
                        Updates.set("genero", artista.getGenero()),
                        Updates.set("tipo", artista.getTipo().name())))
                .getMatchedCount() > 0;
    }

    public boolean eliminar(String id) {
        return collection.deleteOne(Filters.eq("_id", new ObjectId(id)))
                .getDeletedCount() > 0;
    }

    private List<Artista> buscar(Bson filtro) {
        List<Artista> artistas = new ArrayList<>();
        collection.find(filtro).map(ArtistaMapper::aObjeto).into(artistas);
        return artistas;
    }

    private Bson filtroGenerosPermitidos(Collection<String> excluidos) {
        if (excluidos == null || excluidos.isEmpty()) {
            return Filters.empty();
        }
        List<BsonRegularExpression> expresiones = excluidos.stream()
                .filter(g -> g != null && !g.isBlank())
                .map(TextoRegex::igualA).toList();
        return expresiones.isEmpty() ? Filters.empty() : Filters.nin("genero", expresiones);
    }
}
