package com.bda.mapper;

import java.util.List;

import org.bson.Document;

import com.bda.domain.Favorito;
import com.bda.enums.TipoFavorito;

public final class FavoritoMapper {

    public static final String CAMPO = "favoritos";

    private FavoritoMapper() {
    }

    public static Document aDocumento(Favorito favorito) {
        return new Document("tipoElemento", favorito.getTipoElemento().name())
                .append("nombre", favorito.getNombre())
                .append("genero", favorito.getGenero())
                .append("generosRelacionados", favorito.getGenerosRelacionados())
                .append("imagen", favorito.getImagen())
                .append("artistaNombre", favorito.getArtistaNombre())
                .append("albumNombre", favorito.getAlbumNombre())
                .append("numeroPista", favorito.getNumeroPista())
                .append("duracion", favorito.getDuracion())
                .append("fechaAgregado", favorito.getFechaAgregado());
    }

    public static List<Document> aDocumentos(List<Favorito> favoritos) {
        return favoritos.stream().map(FavoritoMapper::aDocumento).toList();
    }

    public static Favorito aObjeto(Document documento) {
        Favorito favorito = new Favorito();
        favorito.setTipoElemento(TipoFavorito.valueOf(documento.getString("tipoElemento")));
        favorito.setNombre(documento.getString("nombre"));
        favorito.setGenero(documento.getString("genero"));
        favorito.setGenerosRelacionados(documento.getList("generosRelacionados", String.class, List.of()));
        favorito.setImagen(documento.getString("imagen"));
        favorito.setArtistaNombre(documento.getString("artistaNombre"));
        favorito.setAlbumNombre(documento.getString("albumNombre"));
        favorito.setNumeroPista(documento.getInteger("numeroPista"));
        favorito.setDuracion(documento.getInteger("duracion"));
        favorito.setFechaAgregado(documento.getDate("fechaAgregado"));
        return favorito;
    }

    public static List<Favorito> aObjetos(Document usuario) {
        return usuario.getList(CAMPO, Document.class, List.of()).stream()
                .map(FavoritoMapper::aObjeto).toList();
    }
}
