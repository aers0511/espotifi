package com.bda.repository;

import org.bson.Document;
import org.bson.types.ObjectId;

import com.bda.config.MongoConfig;
import com.bda.domain.Usuario;
import com.bda.mapper.UsuarioMapper;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;

public class UsuarioRepository {

    private final MongoCollection<Document> collection;

    public UsuarioRepository() {
        this(MongoConfig.getDatabase());
    }

    public UsuarioRepository(MongoDatabase database) {
        this.collection = database.getCollection("usuarios");
    }

    public void guardar(Usuario usuario) {
        Document documento = UsuarioMapper.aDocumento(usuario);

        collection.insertOne(documento);
        usuario.setId(documento.getObjectId("_id").toString());
    }

    public Usuario buscarPorId(String id) {
        return UsuarioMapper.aObjeto(
                collection.find(Filters.eq("_id", new ObjectId(id))).first());
    }

    public Usuario buscarPorCorreo(String correo) {
        return UsuarioMapper.aObjeto(
                collection.find(Filters.eq("correo", correo)).first());
    }

    public Usuario buscarPorNombreUsuario(String nombreUsuario) {
        return UsuarioMapper.aObjeto(
                collection.find(Filters.eq("nombreUsuario", nombreUsuario)).first());
    }

    public boolean existeCorreo(String correo) {
        return collection.countDocuments(Filters.eq("correo", correo)) > 0;
    }

    public boolean existeNombreUsuario(String nombreUsuario) {
        return collection.countDocuments(Filters.eq("nombreUsuario", nombreUsuario)) > 0;
    }

    public boolean actualizarPerfil(Usuario usuario) {
        if (usuario.getId() == null) {
            return false;
        }

        return collection.updateOne(
                Filters.eq("_id", new ObjectId(usuario.getId())),
                usuario.getPasswordHash() == null
                ? Updates.combine(
                        Updates.set("nombreUsuario", usuario.getNombreUsuario()),
                        Updates.set("correo", usuario.getCorreo()),
                        Updates.set("imagenPerfil", usuario.getImagenPerfil()))
                : Updates.combine(
                        Updates.set("nombreUsuario", usuario.getNombreUsuario()),
                        Updates.set("correo", usuario.getCorreo()),
                        Updates.set("passwordHash", usuario.getPasswordHash()),
                        Updates.set("imagenPerfil", usuario.getImagenPerfil()))
        ).getMatchedCount() > 0;
    }
}
