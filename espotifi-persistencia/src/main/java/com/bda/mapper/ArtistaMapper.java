package com.bda.mapper;

import org.bson.Document;
import org.bson.types.ObjectId;

import com.bda.domain.Artista;
import com.bda.enums.TipoArtista;

public final class ArtistaMapper {

    private ArtistaMapper() {
    }

    public static Document aDocumento(Artista artista) {
        Document documento = new Document()
                .append("nombre", artista.getNombre())
                .append("imagen", artista.getImagen())
                .append("genero", artista.getGenero())
                .append("tipo", artista.getTipo().name())
                .append(IntegranteMapper.CAMPO,
                        IntegranteMapper.aDocumentos(artista.getIntegrantes()));
        if (artista.getId() != null) {
            documento.put("_id", new ObjectId(artista.getId()));
        }
        return documento;
    }

    public static Artista aObjeto(Document documento) {
        if (documento == null) {
            return null;
        }
        Artista artista = new Artista();
        artista.setId(documento.getObjectId("_id").toString());
        artista.setNombre(documento.getString("nombre"));
        artista.setImagen(documento.getString("imagen"));
        artista.setGenero(documento.getString("genero"));
        artista.setTipo(TipoArtista.valueOf(documento.getString("tipo")));
        artista.setIntegrantes(IntegranteMapper.aObjetos(documento));
        return artista;
    }
}
