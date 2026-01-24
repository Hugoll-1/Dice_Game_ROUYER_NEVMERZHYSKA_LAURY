package org.example.demo.repository;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Sorts;
import org.bson.Document;
import org.example.demo.models.Entree;
import org.example.demo.repository.config.MongoConfig;

import java.util.ArrayList;
import java.util.List;

public class EntreeRepositoryMongo implements EntreeRepository {

    private final MongoCollection<Document> collection;

    public EntreeRepositoryMongo() {
        MongoClient client = MongoConfig.getClient();
        MongoDatabase db = client.getDatabase("jeu");
        this.collection = db.getCollection("entrees");
    }

    @Override
    public void save(Entree entree) {
        Document doc = new Document("nom", entree.getNom())
                .append("score", entree.getScore());
        collection.insertOne(doc);
    }

    @Override
    public List<Entree> findAll() {
        List<Entree> list = new ArrayList<>();
        for (Document d : collection.find()) {
            list.add(new Entree(
                    d.getString("nom"),
                    d.getInteger("score")
            ));
        }
        return list;
    }

    @Override
    public Entree findBest() {
        Document d = collection.find()
                .sort(Sorts.descending("score"))
                .first();

        if (d == null) return null;

        return new Entree(
                d.getString("nom"),
                d.getInteger("score")
        );
    }
}

