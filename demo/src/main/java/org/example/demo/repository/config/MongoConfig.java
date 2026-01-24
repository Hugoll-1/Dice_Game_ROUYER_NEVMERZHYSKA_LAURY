package org.example.demo.repository.config;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;

public class MongoConfig {

    private static MongoClient client;

    public static MongoClient getClient() {
        if (client == null) {
            String mongoUrl = System.getenv("MONGO_URL");

            // Si la variable d'environnement n'existe pas, utiliser l'URL locale par défaut
            if (mongoUrl == null || mongoUrl.isEmpty()) {
                mongoUrl = "mongodb://localhost:27017";
            }

            client = MongoClients.create(mongoUrl);
            System.out.println("[MongoDB] Connexion établie à : " + mongoUrl);
        }
        return client;
    }

    public static void closeClient() {
        if (client != null) {
            client.close();
            client = null;
            System.out.println("[MongoDB] Connexion fermée");
        }
    }
}

