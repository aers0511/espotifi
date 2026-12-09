package com.bda.repository;

import java.util.Date;
import java.util.List;
import java.util.Objects;

import org.bson.Document;
import org.bson.types.ObjectId;

import com.bda.config.MongoConfig;
import com.bda.domain.Favorito;
import com.bda.enums.TipoFavorito;
import com.bda.mapper.FavoritoMapper;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Projections;
import com.mongodb.client.model.Updates;

public class FavoritoRepository {

    private static final String CAMPO = FavoritoMapper.CAMPO;
    private final MongoCollection<Document> usuarios;

    public FavoritoRepository() {
        this(MongoConfig.getDatabase());
    }

    public FavoritoRepository(MongoDatabase database) {
        this.usuarios = database.getCollection("usuarios");
    }

    public boolean agregar(String usuarioId, Favorito favorito) {
        if (favorito == null || favorito.getTipoElemento() == null
                || favorito.getGenero() == null || favorito.getNombre() == null) {
            return false;
        }
        return usuarios.updateOne(
                Filters.and(
                        Filters.eq("_id", new ObjectId(usuarioId)),
                        Filters.not(Filters.elemMatch(CAMPO, criterioIdentidad(favorito))),

                        filtroGenerosFavoritosPermitidos(favorito)),
                Updates.push(CAMPO, FavoritoMapper.aDocumento(favorito)))
                .getModifiedCount() > 0;
    }

    public List<Favorito> buscarPorUsuario(String usuarioId) {
        Document documento = usuarios.find(Filters.eq("_id", new ObjectId(usuarioId)))
                .projection(Projections.include(CAMPO, "generosNoDeseados")).first();
        if (documento == null) {
            return List.of();
        }
        List<String> restringidos = documento.getList("generosNoDeseados", Document.class, List.of())
                .stream().map(g -> g.getString("genero")).filter(Objects::nonNull).toList();
        return FavoritoMapper.aObjetos(documento).stream()
                .filter(f -> f.getGenerosRelacionados().stream()
                        .noneMatch(rel -> restringidos.stream().anyMatch(g -> g.equalsIgnoreCase(rel))))
                .toList();
    }

    public List<Favorito> buscar(String usuarioId, TipoFavorito tipo,
            String genero, Date desde, Date hasta) {
        return buscarPorUsuario(usuarioId).stream()
                .filter(f -> tipo == null || f.getTipoElemento() == tipo)
                .filter(f -> genero == null || genero.isBlank()
                        || f.getGenerosRelacionados().stream().anyMatch(g -> g.equalsIgnoreCase(genero)))
                .filter(f -> desde == null || (f.getFechaAgregado() != null
                        && !f.getFechaAgregado().before(desde)))
                .filter(f -> hasta == null || (f.getFechaAgregado() != null
                        && !f.getFechaAgregado().after(hasta)))
                .toList();
    }

    public List<Favorito> buscarPorTipo(String usuarioId, TipoFavorito tipo) {
        return buscar(usuarioId, tipo, null, null, null);
    }

    public List<Favorito> buscarPorGenero(String usuarioId, String genero) {
        return buscar(usuarioId, null, genero, null, null);
    }

    public List<Favorito> buscarPorFechaAgregado(String usuarioId, Date desde, Date hasta) {
        return buscar(usuarioId, null, null, desde, hasta);
    }

    public boolean existe(String usuarioId, Favorito favorito) {
        return usuarios.countDocuments(Filters.and(
                Filters.eq("_id", new ObjectId(usuarioId)),
                Filters.elemMatch(CAMPO, criterioIdentidad(favorito)))) > 0;
    }

    public boolean eliminar(String usuarioId, Favorito favorito) {
        return usuarios.updateOne(
                Filters.eq("_id", new ObjectId(usuarioId)),
                Updates.pull(CAMPO, criterioIdentidad(favorito)))
                .getModifiedCount() > 0;
    }

    public long contarPorGenero(String usuarioId, String genero) {
        Document usuario = usuarios.find(Filters.eq("_id", new ObjectId(usuarioId)))
                .projection(Projections.include(CAMPO)).first();
        if (usuario == null) {
            return 0;
        }
        return FavoritoMapper.aObjetos(usuario).stream()
                .filter(f -> f.getGenerosRelacionados().stream().anyMatch(g -> g.equalsIgnoreCase(genero)))
                .count();
    }

    public boolean eliminarPorGenero(String usuarioId, String genero) {
        return usuarios.updateOne(
                Filters.eq("_id", new ObjectId(usuarioId)),
                Updates.pull(CAMPO, Filters.or(
                        Filters.eq("genero", TextoRegex.igualA(genero)),
                        Filters.eq("generosRelacionados", TextoRegex.igualA(genero)))))
                .getModifiedCount() > 0;
    }

    private org.bson.conversions.Bson filtroGenerosFavoritosPermitidos(Favorito favorito) {
        List<org.bson.BsonRegularExpression> generos = favorito.getGenerosRelacionados().stream()
                .filter(Objects::nonNull).filter(g -> !g.isBlank())
                .map(TextoRegex::igualA).toList();
        if (generos.isEmpty()) {
            return Filters.empty();
        }
        return Filters.nin("generosNoDeseados.genero", generos);
    }

    private Document criterioIdentidad(Favorito favorito) {
        Document criterio = new Document("tipoElemento", favorito.getTipoElemento().name())
                .append("nombre", favorito.getNombre())
                .append("genero", favorito.getGenero())
                .append("imagen", favorito.getImagen());
        if (favorito.getTipoElemento() == TipoFavorito.ALBUM
                || favorito.getTipoElemento() == TipoFavorito.CANCION) {
            criterio.append("artistaNombre", favorito.getArtistaNombre());
        }
        if (favorito.getTipoElemento() == TipoFavorito.CANCION) {
            criterio.append("albumNombre", favorito.getAlbumNombre())
                    .append("numeroPista", favorito.getNumeroPista());
        }
        return criterio;
    }
}
