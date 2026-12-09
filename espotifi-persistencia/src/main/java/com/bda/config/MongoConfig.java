package com.bda.config;

import com.mongodb.ConnectionString;
import com.mongodb.MongoClientSettings;
import java.util.concurrent.TimeUnit;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;

public final class MongoConfig {

    private static final String URI = System.getenv().getOrDefault(
            "ESPOTIFI_MONGODB_URI", "mongodb://localhost:27017");
    private static final String DATABASE_NAME = System.getenv().getOrDefault(
            "ESPOTIFI_DB_NAME", "bibliotecaMusical1");

    private static MongoClient mongoClient;
    private static MongoDatabase database;

    private MongoConfig() { }

    public static synchronized MongoDatabase getDatabase() {
        if (mongoClient == null) {
            MongoClient candidato = MongoClients.create(MongoClientSettings.builder()
                    .applyConnectionString(new ConnectionString(URI))
                    .applyToClusterSettings(b -> b.serverSelectionTimeout(5, TimeUnit.SECONDS))
                    .build());
            try {
                MongoDatabase db = candidato.getDatabase(DATABASE_NAME);
                MongoIndices.crear(db);
                mongoClient = candidato;
                database = db;
            } catch (RuntimeException e) {
                candidato.close();
                throw new IllegalStateException("No se pudo conectar o preparar MongoDB. Revisa el servidor y la base " + DATABASE_NAME + ". " + e.getMessage(), e);
            }
        }
        return database;
    }

    public static synchronized void closeConnection() {
        if (mongoClient != null) {
            mongoClient.close();
            mongoClient = null;
            database = null;
        }
    }

    public static String getDatabaseName() { return DATABASE_NAME; }
}
