package com.bda.mapper;

import org.bson.Document;

import com.bda.domain.Usuario;

public final class UsuarioMapper {

    private UsuarioMapper() {
    }

    public static Document aDocumento(Usuario usuario) {
        return new Document()
                .append("nombreUsuario", usuario.getNombreUsuario())
                .append("correo", usuario.getCorreo())
                .append("passwordHash", usuario.getPasswordHash())
                .append("imagenPerfil", usuario.getImagenPerfil())
                .append("fechaRegistro", usuario.getFechaRegistro())
                .append(FavoritoMapper.CAMPO,
                        FavoritoMapper.aDocumentos(usuario.getFavoritos()))
                .append(GeneroNoDeseadoMapper.CAMPO,
                        GeneroNoDeseadoMapper.aDocumentos(
                                usuario.getGenerosNoDeseados()));
    }

    public static Usuario aObjeto(Document documento) {
        if (documento == null) {
            return null;
        }

        Usuario usuario = new Usuario();

        usuario.setId(documento.getObjectId("_id").toString());
        usuario.setNombreUsuario(documento.getString("nombreUsuario"));
        usuario.setCorreo(documento.getString("correo"));
        usuario.setPasswordHash(documento.getString("passwordHash"));
        usuario.setImagenPerfil(documento.getString("imagenPerfil"));
        usuario.setFechaRegistro(documento.getDate("fechaRegistro"));
        usuario.setFavoritos(FavoritoMapper.aObjetos(documento));
        usuario.setGenerosNoDeseados(GeneroNoDeseadoMapper.aObjetos(documento));

        return usuario;
    }
}
