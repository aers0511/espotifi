package com.bda.config;

import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.IndexOptions;
import com.mongodb.client.model.Indexes;

final class MongoIndices {

    private MongoIndices() {
    }

    static void crear(MongoDatabase database) {
        IndexOptions unico = new IndexOptions().unique(true);
        database.getCollection("usuarios").createIndex(Indexes.ascending("correo"), unico);
        database.getCollection("usuarios").createIndex(Indexes.ascending("nombreUsuario"), unico);

        database.getCollection("artistas").createIndex(Indexes.ascending("nombre"));
        database.getCollection("artistas").createIndex(Indexes.ascending("genero"));
        database.getCollection("artistas").createIndex(Indexes.ascending("tipo"));
        database.getCollection("artistas").createIndex(Indexes.ascending("integrantes.nombreArtisticoEnBanda"));

        database.getCollection("albumes").createIndex(Indexes.ascending("nombre"));
        database.getCollection("albumes").createIndex(Indexes.ascending("genero"));
        database.getCollection("albumes").createIndex(Indexes.ascending("fechaLanzamiento"));
        database.getCollection("albumes").createIndex(Indexes.ascending("artista.nombre"));
        database.getCollection("albumes").createIndex(Indexes.ascending("canciones.nombre"));

        database.getCollection("usuarios").createIndex(Indexes.ascending("favoritos.tipoElemento"));
        database.getCollection("usuarios").createIndex(Indexes.ascending("favoritos.genero"));
        database.getCollection("usuarios").createIndex(Indexes.ascending("favoritos.fechaAgregado"));
        database.getCollection("usuarios").createIndex(Indexes.ascending("generosNoDeseados.genero"));
    }
}
