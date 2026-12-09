package com.bda.mapper;

import org.bson.Document;
import org.bson.types.ObjectId;

import com.bda.domain.Album;
import com.bda.domain.ArtistaResumen;
import com.bda.enums.TipoArtista;

public final class AlbumMapper {

    private AlbumMapper() {
    }

    public static Document aDocumento(Album album) {
        Document documento = new Document()
                .append("nombre", album.getNombre())
                .append("fechaLanzamiento", album.getFechaLanzamiento())
                .append("genero", album.getGenero())
                .append("portada", album.getPortada())
                .append("artista", artistaADocumento(album.getArtista()))
                .append(CancionMapper.CAMPO, CancionMapper.aDocumentos(album.getCanciones()));
        if (album.getId() != null) {
            documento.put("_id", new ObjectId(album.getId()));
        }
        return documento;
    }

    public static Album aObjeto(Document documento) {
        if (documento == null) {
            return null;
        }
        Album album = new Album();
        album.setId(documento.getObjectId("_id").toString());
        album.setNombre(documento.getString("nombre"));
        album.setFechaLanzamiento(documento.getDate("fechaLanzamiento"));
        album.setGenero(documento.getString("genero"));
        album.setPortada(documento.getString("portada"));
        album.setArtista(documentoAArtista(documento.get("artista", Document.class)));
        album.setCanciones(CancionMapper.aObjetos(documento));
        return album;
    }

    public static Document artistaADocumento(ArtistaResumen artista) {
        if (artista == null) {
            return null;
        }
        return new Document("nombre", artista.getNombre())
                .append("tipo", artista.getTipo() == null ? null : artista.getTipo().name())
                .append("genero", artista.getGenero())
                .append("imagen", artista.getImagen());
    }

    private static ArtistaResumen documentoAArtista(Document documento) {
        if (documento == null) {
            return null;
        }
        String tipo = documento.getString("tipo");
        return new ArtistaResumen(documento.getString("nombre"),
                tipo == null ? null : TipoArtista.valueOf(tipo),
                documento.getString("genero"), documento.getString("imagen"));
    }
}
