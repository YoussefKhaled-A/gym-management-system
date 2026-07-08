package com.gym.service;

import com.gym.model.Session;
import com.gym.repository.SessionRepository;
import java.util.*;

public class SessionService {
    private SessionRepository sessionRepository;  // ✅ Now uses MongoDB!
    private AttendanceService attendanceService;

    public SessionService() {
        this.sessionRepository = new SessionRepository();  // ✅ MongoDB or in-memory
        this.attendanceService = new AttendanceService();
    }

    public Session bookSession(String memberId, String trainerId, Date date, String startTime, String endTime) {
        Session session = new Session(memberId, trainerId, date, startTime, endTime);
        sessionRepository.save(session);  // ✅ Saved to MongoDB
        System.out.println("✓ Session booked: " + session.getSessionId());
        return session;
    }

    public void markSessionCompleted(String sessionId) {
        Session session = sessionRepository.findById(sessionId);  // ✅ Retrieved from MongoDB
        if (session != null) {
            session.markCompleted();
            sessionRepository.update(session);  // ✅ Updated in MongoDB

            // Automatically record attendance
            attendanceService.recordSessionAttendance(session.getMemberId(), sessionId);
            System.out.println("✓ Session completed and attendance recorded");
        }
    }

    public void cancelSession(String sessionId) {
        Session session = sessionRepository.findById(sessionId);  // ✅ Retrieved from MongoDB
        if (session != null) {
            session.cancel();
            sessionRepository.update(session);  // ✅ Updated in MongoDB
        }
    }

    public void rescheduleSession(String sessionId, Date newDateTime) {
        Session session = sessionRepository.findById(sessionId);  // ✅ Retrieved from MongoDB
        if (session != null) {
            session.reschedule(newDateTime);
            sessionRepository.update(session);  // ✅ Updated in MongoDB
        }
    }

    public Session findSessionById(String sessionId) {
        return sessionRepository.findById(sessionId);  // ✅ Retrieved from MongoDB
    }

    public List<Session> getAllSessions() {
        return sessionRepository.findAll();  // ✅ Retrieved from MongoDB
    }

    public List<Session> getSessionsByMemberId(String memberId) {
        return sessionRepository.findByMemberId(memberId);  // ✅ Retrieved from MongoDB
    }
}