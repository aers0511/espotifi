package com.bda.mapper;

import java.util.Comparator;
import java.util.List;

import org.bson.Document;
import org.bson.types.ObjectId;

import com.bda.domain.Cancion;

public final class CancionMapper {

    public static final String CAMPO = "canciones";

    private CancionMapper() {
    }

    public static Document aDocumento(Cancion cancion) {
        if (cancion.getId() == null) {
            cancion.setId(new ObjectId().toString());
        }
        return new Document("_id", new ObjectId(cancion.getId()))
                .append("nombre", cancion.getNombre())
                .append("duracion", cancion.getDuracion())
                .append("numeroPista", cancion.getNumeroPista());
    }

    public static List<Document> aDocumentos(List<Cancion> canciones) {
        return canciones.stream().map(CancionMapper::aDocumento).toList();
    }

    public static Cancion aObjeto(Document documento) {
        Cancion cancion = new Cancion();
        cancion.setId(documento.getObjectId("_id").toString());
        cancion.setNombre(documento.getString("nombre"));
        cancion.setDuracion(documento.getInteger("duracion", 0));
        cancion.setNumeroPista(documento.getInteger("numeroPista", 0));
        return cancion;
    }

    public static List<Cancion> aObjetos(Document album) {
        Document artista = album.get("artista", Document.class);
        String artistaNombre = artista == null ? null : artista.getString("nombre");
        return album.getList(CAMPO, Document.class, List.of()).stream()
                .map(documento -> {
                    Cancion cancion = aObjeto(documento);
                    cancion.setAlbumNombre(album.getString("nombre"));
                    cancion.setArtistaNombre(artistaNombre);
                    cancion.setGenero(album.getString("genero"));
                    cancion.setPortada(album.getString("portada"));
                    return cancion;
                })
                .sorted(Comparator.comparingInt(Cancion::getNumeroPista))
                .toList();
    }
}
