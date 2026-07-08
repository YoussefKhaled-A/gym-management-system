package com.gym.util;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;

/**
 * MongoDB Connection Manager
 * Connects to LOCAL MongoDB (MongoDB Compass on localhost:27017)
 */
public class MongoDBConnection {
    private static MongoClient mongoClient;
    private static MongoDatabase database;

    // ✅ LOCAL MongoDB connection (MongoDB Compass)
    private static final String CONNECTION_STRING = "mongodb://localhost:27017";

    // Database name (will be created automatically if it doesn't exist)
    private static final String DATABASE_NAME = "GymManagementDB";

    /**
     * Get database connection
     * Creates connection on first call, reuses it afterwards
     */
    public static MongoDatabase getDatabase() {
        if (database == null) {
            connect();
        }
        return database;
    }

    /**
     * Connect to MongoDB
     * Tries to connect to local MongoDB, falls back to in-memory if it fails
     */
    private static void connect() {
        try {
            System.out.println("Connecting to MongoDB at localhost:27017...");

            // Connect to MongoDB
            mongoClient = MongoClients.create(CONNECTION_STRING);
            database = mongoClient.getDatabase(DATABASE_NAME);

            // Test the connection with a ping
            database.runCommand(new org.bson.Document("ping", 1));

            System.out.println("✓ Connected to MongoDB: " + DATABASE_NAME);
            System.out.println("✓ Database: " + DATABASE_NAME);

        } catch (Exception e) {
            System.err.println("⚠ MongoDB Connection Failed: " + e.getMessage());
            System.err.println("✓ Application will use IN-MEMORY storage instead");
            System.err.println("  (All data will be stored in RAM during this session)");

            // Set database to null so repositories know to use in-memory
            database = null;
            mongoClient = null;
        }
    }

    /**
     * Close MongoDB connection
     */
    public static void close() {
        if (mongoClient != null) {
            mongoClient.close();
            System.out.println("✓ MongoDB connection closed");
        }
    }

    /**
     * Check if connected to MongoDB
     * @return true if connected, false if using in-memory
     */
    public static boolean isConnected() {
        return database != null;
    }
}