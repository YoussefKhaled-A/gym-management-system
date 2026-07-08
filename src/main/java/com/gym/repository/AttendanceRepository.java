package com.gym.repository;

import com.gym.model.Attendance;
import com.gym.model.AttendanceType;
import com.gym.util.MongoDBConnection;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

import java.util.ArrayList;
import java.util.List;

import static com.mongodb.client.model.Filters.eq;

public class AttendanceRepository {
    private MongoCollection<Document> collection;
    private boolean useDatabase;

    // Fallback in-memory storage
    private List<Attendance> inMemoryAttendances;

    public AttendanceRepository() {
        try {
            MongoDatabase database = MongoDBConnection.getDatabase();
            if (database != null) {
                this.collection = database.getCollection("attendances");
                this.useDatabase = true;
                System.out.println("✓ AttendanceRepository using MongoDB");
            } else {
                this.useDatabase = false;
                this.inMemoryAttendances = new ArrayList<>();
                System.out.println("⚠ AttendanceRepository using in-memory storage");
            }
        } catch (Exception e) {
            this.useDatabase = false;
            this.inMemoryAttendances = new ArrayList<>();
            System.out.println("⚠ AttendanceRepository using in-memory storage");
        }
    }

    // Save attendance
    public void save(Attendance attendance) {
        if (useDatabase) {
            Document doc = attendanceToDocument(attendance);
            collection.insertOne(doc);
            System.out.println("✓ Attendance saved to MongoDB: " + attendance.getAttendanceId());
        } else {
            inMemoryAttendances.add(attendance);
            System.out.println("✓ Attendance saved to memory: " + attendance.getAttendanceId());
        }
    }

    // Find by ID
    public Attendance findById(String attendanceId) {
        if (useDatabase) {
            Document doc = collection.find(eq("attendanceId", attendanceId)).first();
            if (doc != null) {
                return documentToAttendance(doc);
            }
            return null;
        } else {
            for (Attendance attendance : inMemoryAttendances) {
                if (attendance.getAttendanceId().equals(attendanceId)) {
                    return attendance;
                }
            }
            return null;
        }
    }

    // Update attendance
    public void update(Attendance attendance) {
        if (useDatabase) {
            Document doc = attendanceToDocument(attendance);
            collection.replaceOne(eq("attendanceId", attendance.getAttendanceId()), doc);
            System.out.println("✓ Attendance updated in MongoDB");
        } else {
            System.out.println("✓ Attendance updated in memory");
        }
    }

    // Find by member ID
    public List<Attendance> findByMemberId(String memberId) {
        if (useDatabase) {
            List<Attendance> attendances = new ArrayList<>();
            for (Document doc : collection.find(eq("memberId", memberId))) {
                attendances.add(documentToAttendance(doc));
            }
            return attendances;
        } else {
            List<Attendance> result = new ArrayList<>();
            for (Attendance attendance : inMemoryAttendances) {
                if (attendance.getMemberId().equals(memberId)) {
                    result.add(attendance);
                }
            }
            return result;
        }
    }

    // Find by session ID
    public List<Attendance> findBySessionId(String sessionId) {
        if (useDatabase) {
            List<Attendance> attendances = new ArrayList<>();
            for (Document doc : collection.find(eq("sessionId", sessionId))) {
                attendances.add(documentToAttendance(doc));
            }
            return attendances;
        } else {
            List<Attendance> result = new ArrayList<>();
            for (Attendance attendance : inMemoryAttendances) {
                if (sessionId.equals(attendance.getSessionId())) {
                    result.add(attendance);
                }
            }
            return result;
        }
    }

    // Get all attendances
    public List<Attendance> findAll() {
        if (useDatabase) {
            List<Attendance> attendances = new ArrayList<>();
            for (Document doc : collection.find()) {
                attendances.add(documentToAttendance(doc));
            }
            return attendances;
        } else {
            return new ArrayList<>(inMemoryAttendances);
        }
    }

    // Convert Attendance to Document
    private Document attendanceToDocument(Attendance attendance) {
        return new Document("attendanceId", attendance.getAttendanceId())
                .append("memberId", attendance.getMemberId())
                .append("sessionId", attendance.getSessionId())
                .append("checkInTime", attendance.getCheckInTime())
                .append("checkOutTime", attendance.getCheckOutTime())
                .append("date", attendance.getDate())
                .append("type", attendance.getType() != null ? attendance.getType().name() : null);
    }

    // Convert Document to Attendance
    private Attendance documentToAttendance(Document doc) {
        Attendance attendance = new Attendance();
        attendance.setAttendanceId(doc.getString("attendanceId"));
        attendance.setMemberId(doc.getString("memberId"));
        attendance.setSessionId(doc.getString("sessionId"));
        attendance.setCheckInTime(doc.getDate("checkInTime"));
        attendance.setCheckOutTime(doc.getDate("checkOutTime"));
        attendance.setDate(doc.getDate("date"));

        String typeStr = doc.getString("type");
        if (typeStr != null) {
            attendance.setType(AttendanceType.valueOf(typeStr));
        }

        return attendance;
    }
}