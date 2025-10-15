package com.example.corporategraph;

import org.bson.Document;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoCursor;
import com.mongodb.client.MongoDatabase;
import static com.mongodb.client.model.Filters.eq;

public class KnowledgeGraphDAO {
    private MongoCollection<Document> collection;

    public KnowledgeGraphDAO() {
        MongoDatabase database = MongoUtil.getDatabase();
        collection = database.getCollection("CorporateEntities");
    }

    // Create
    public void insertEntity(KnowledgeEntity entity) {
        collection.insertOne(entity.toDocument());
        System.out.println(" Entity added successfully!");
    }

    // Read
    public void listEntities() {
        try (MongoCursor<Document> cursor = collection.find().iterator()) {
            System.out.println("\n--- Corporate Knowledge Graph Entities ---");
            while (cursor.hasNext()) {
                System.out.println(cursor.next().toJson());
            }
        }
    }

    // Update
    public void updateEntity(String name, String newDescription) {
        collection.updateOne(eq("name", name), new Document("$set", new Document("description", newDescription)));
        System.out.println(" Entity updated successfully!");
    }

    // Delete
    public void deleteEntity(String name) {
        collection.deleteOne(eq("name", name));
        System.out.println(" Entity deleted successfully!");
    }
}
