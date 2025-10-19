package com.example.first;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static com.mongodb.client.model.Filters.eq;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MongoDBIntegrationTest {

    private static MongoClient mongoClient;
    private static MongoDatabase database;
    private static MongoCollection<Document> collection;

    @BeforeAll
    static void setUp() {
        mongoClient = MongoClients.create("mongodb+srv://nechama860_db_user:GK3IQu9fxTarf9Ga@cluster0.m5aiwln.mongodb.net/test?retryWrites=true&w=majority");

        database = mongoClient.getDatabase("test");
        collection = database.getCollection("users");
    }

    @BeforeEach
    void cleanUp() {
        collection.deleteMany(new Document());
    }

    @AfterAll
    static void tearDown() {
        mongoClient.close();
    }

    @Test
    void testInsertDocument() {
        Document user = new Document("_id", "some-user-id")
                .append("name", "John Doe");
        collection.insertOne(user);

        Document insertedUser = collection.find(eq("_id", "some-user-id")).first();
        assertEquals("John Doe", insertedUser.getString("name"));
    }

    // Add more tests for read, update, delete operations
}