package com.example.corporategraph;

import org.bson.Document;

public class KnowledgeEntity {
    private String name;
    private String type;
    private String description;
    private String relatedTo;

    public KnowledgeEntity(String name, String type, String description, String relatedTo) {
        this.name = name;
        this.type = type;
        this.description = description;
        this.relatedTo = relatedTo;
    }

    public Document toDocument() {
        return new Document("name", name)
                .append("type", type)
                .append("description", description)
                .append("relatedTo", relatedTo);
    }

    @Override
    public String toString() {
        return "KnowledgeEntity{" +
                "name='" + name + '\'' +
                ", type='" + type + '\'' +
                ", description='" + description + '\'' +
                ", relatedTo='" + relatedTo + '\'' +
                '}';
    }
}
