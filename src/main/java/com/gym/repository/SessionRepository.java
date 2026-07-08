package com.gym.repository;

import com.gym.model.Session;
import com.gym.util.MongoDBConnection;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import static com.mongodb.client.model.Filters.eq;

public class SessionRepository {
    private MongoCollection<Document> collection;
    private boolean useDatabase;

    // Fallback in-memory storage if MongoDB not available
    private List<Session> inMemorySessions;

    public SessionRepository() {
        try {
            MongoDatabase database = MongoDBConnection.getDatabase();
            if (database != null) {
                this.collection = database.getCollection("sessions");
                this.useDatabase = true;
                System.out.println("✓ SessionRepository using MongoDB");
            } else {
                this.useDatabase = false;
                this.inMemorySessions = new ArrayList<>();
                System.out.println("⚠ SessionRepository using in-memory storage");
            }
        } catch (Exception e) {
            this.useDatabase = false;
            this.inMemorySessions = new ArrayList<>();
            System.out.println("⚠ SessionRepository using in-memory storage (MongoDB unavailable)");
        }
    }

    // Save session to database
    public void save(Session session) {
        if (useDatabase) {
            Document doc = sessionToDocument(session);
            collection.insertOne(doc);
            System.out.println("✓ Session saved to MongoDB: " + session.getSessionId());
        } else {
            inMemorySessions.add(session);
            System.out.println("✓ Session saved to memory: " + session.getSessionId());
        }
    }

    // Find session by ID
    public Session findById(String sessionId) {
        if (useDatabase) {
            Document doc = collection.find(eq("sessionId", sessionId)).first();
            if (doc != null) {
                return documentToSession(doc);
            }
            return null;
        } else {
            for (Session session : inMemorySessions) {
                if (session.getSessionId().equals(sessionId)) {
                    return session;
                }
            }
            return null;
        }
    }

    // Update session
    public void update(Session session) {
        if (useDatabase) {
            Document doc = sessionToDocument(session);
            collection.replaceOne(eq("sessionId", session.getSessionId()), doc);
            System.out.println("✓ Session updated in MongoDB: " + session.getSessionId());
        } else {
            // In-memory update (object reference already updated)
            System.out.println("✓ Session updated in memory: " + session.getSessionId());
        }
    }

    // Delete session
    public void delete(String sessionId) {
        if (useDatabase) {
            collection.deleteOne(eq("sessionId", sessionId));
            System.out.println("✓ Session deleted from MongoDB: " + sessionId);
        } else {
            inMemorySessions.removeIf(s -> s.getSessionId().equals(sessionId));
            System.out.println("✓ Session deleted from memory: " + sessionId);
        }
    }

    // Get all sessions
    public List<Session> findAll() {
        if (useDatabase) {
            List<Session> sessions = new ArrayList<>();
            for (Document doc : collection.find()) {
                sessions.add(documentToSession(doc));
            }
            return sessions;
        } else {
            return new ArrayList<>(inMemorySessions);
        }
    }

    // Find sessions by member ID
    public List<Session> findByMemberId(String memberId) {
        if (useDatabase) {
            List<Session> sessions = new ArrayList<>();
            for (Document doc : collection.find(eq("memberId", memberId))) {
                sessions.add(documentToSession(doc));
            }
            return sessions;
        } else {
            List<Session> result = new ArrayList<>();
            for (Session session : inMemorySessions) {
                if (session.getMemberId().equals(memberId)) {
                    result.add(session);
                }
            }
            return result;
        }
    }

    // Convert Session to MongoDB Document
    private Document sessionToDocument(Session session) {
        return new Document("sessionId", session.getSessionId())
                .append("memberId", session.getMemberId())
                .append("trainerId", session.getTrainerId())
                .append("date", session.getDate())
                .append("startTime", session.getStartTime())
                .append("endTime", session.getEndTime())
                .append("location", session.getLocation())
                .append("type", session.getType())
                .append("state", session.getStateName());  // Store state name as string
    }

    // Convert MongoDB Document to Session
    private Session documentToSession(Document doc) {
        Session session = new Session();
        session.setSessionId(doc.getString("sessionId"));
        session.setMemberId(doc.getString("memberId"));
        session.setTrainerId(doc.getString("trainerId"));
        session.setDate(doc.getDate("date"));
        session.setStartTime(doc.getString("startTime"));
        session.setEndTime(doc.getString("endTime"));
        session.setLocation(doc.getString("location"));
        session.setType(doc.getString("type"));

        // Reconstruct state based on state name
        String stateName = doc.getString("state");
        // Note: State will default to BookedState in constructor
        // In a full implementation, you'd restore the correct state here

        return session;
    }
}