package com.bda.repository;

import com.bda.config.MongoConfig;
import com.bda.domain.Usuario;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.ReplaceOptions;
import org.bson.Document;
import org.bson.types.ObjectId;

import java.util.ArrayList;
import java.util.List;

public class UsuarioRepository {

    private final MongoCollection<Document> collection;

    public UsuarioRepository() {
        this.collection = MongoConfig.getDatabase()
                .getCollection("usuarios");
    }

    public void guardar(Usuario usuario) {
        Document documento = new Document()
                .append("nombreUsuario", usuario.getNombreUsuario())
                .append("correo", usuario.getCorreo())
                .append("passwordHash", usuario.getPasswordHash())
                .append("imagenPerfil", usuario.getImagenPerfil())
                .append("fechaRegistro", usuario.getFechaRegistro());

        collection.insertOne(documento);
        usuario.setId(documento.getObjectId("_id").toString());
    }

    public Usuario buscarPorId(String id) {
        Document documento = collection.find(
                Filters.eq("_id", new ObjectId(id))
        ).first();

        return convertir(documento);
    }

    public Usuario buscarPorCorreo(String correo) {
        Document documento = collection.find(
                Filters.eq("correo", correo)
        ).first();

        return convertir(documento);
    }

    public Usuario buscarPorNombreUsuario(String nombreUsuario) {
        Document documento = collection.find(
                Filters.eq("nombreUsuario", nombreUsuario)
        ).first();

        return convertir(documento);
    }

    public List<Usuario> listarTodos() {
        List<Usuario> usuarios = new ArrayList<>();

        for (Document documento : collection.find()) {
            usuarios.add(convertir(documento));
        }

        return usuarios;
    }

    public boolean actualizar(Usuario usuario) {
        if (usuario.getId() == null) {
            return false;
        }

        Document documento = convertirADocumento(usuario);

        return collection.replaceOne(
                Filters.eq("_id", new ObjectId(usuario.getId())),
                documento,
                new ReplaceOptions().upsert(false)
        ).getModifiedCount() > 0;
    }

    private Usuario convertir(Document documento) {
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

        return usuario;
    }

    private Document convertirADocumento(Usuario usuario) {
        return new Document()
                .append("nombreUsuario", usuario.getNombreUsuario())
                .append("correo", usuario.getCorreo())
                .append("passwordHash", usuario.getPasswordHash())
                .append("imagenPerfil", usuario.getImagenPerfil())
                .append("fechaRegistro", usuario.getFechaRegistro());
    }
}
