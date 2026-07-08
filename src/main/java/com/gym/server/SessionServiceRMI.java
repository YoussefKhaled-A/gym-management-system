package com.gym.server;

import com.gym.model.Session;
import com.gym.model.Attendance;
import com.gym.model.AttendanceType;
import com.gym.repository.SessionRepository;
import com.gym.repository.AttendanceRepository;
import com.gym.rmi.SessionServiceInterface;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.Date;
import java.util.List;

/**
 * Server-side implementation of SessionService for RMI
 *
 * IMPORTANT:
 * - Must extend UnicastRemoteObject
 * - Must implement SessionServiceInterface
 * - Constructor must throw RemoteException
 * - This class runs on the SERVER
 */
public class SessionServiceRMI extends UnicastRemoteObject implements SessionServiceInterface {

    private SessionRepository sessionRepository;
    private AttendanceRepository attendanceRepository;

    /**
     * Constructor - MUST throw RemoteException
     * Initializes repositories with automatic MongoDB/in-memory fallback
     */
    public SessionServiceRMI() throws RemoteException {
        super(); // Call UnicastRemoteObject constructor - REQUIRED!

        // Initialize repositories (they auto-detect MongoDB availability)
        this.sessionRepository = new SessionRepository();
        this.attendanceRepository = new AttendanceRepository();

        System.out.println("✓ SessionServiceRMI initialized");
    }

    @Override
    public Session bookSession(String memberId, String trainerId, Date date,
                               String startTime, String endTime) throws RemoteException {
        try {
            // Create new session
            Session session = new Session(memberId, trainerId, date, startTime, endTime);

            // Save to database/memory
            sessionRepository.save(session);

            System.out.println("✓ [RMI] Session booked: " + session.getSessionId() +
                    " for member: " + memberId);

            return session;

        } catch (Exception e) {
            System.err.println("✗ [RMI] Failed to book session: " + e.getMessage());
            throw new RemoteException("Failed to book session", e);
        }
    }

    @Override
    public void completeSession(String sessionId) throws RemoteException {
        try {
            Session session = sessionRepository.findById(sessionId);

            if (session == null) {
                throw new RemoteException("Session not found: " + sessionId);
            }

            // Use State Pattern to mark completed
            session.markCompleted();
            sessionRepository.update(session);

            // ✅ FIXED: Create attendance record directly using repository
            Attendance attendance = new Attendance();
            attendance.setMemberId(session.getMemberId());
            attendance.setSessionId(sessionId);
            attendance.setType(AttendanceType.SESSION_BASED);
            attendance.setCheckInTime(new Date());
            attendance.setDate(new Date());
            attendanceRepository.save(attendance);

            System.out.println("✓ [RMI] Session completed: " + sessionId);

        } catch (Exception e) {
            System.err.println("✗ [RMI] Failed to complete session: " + e.getMessage());
            throw new RemoteException("Failed to complete session", e);
        }
    }

    @Override
    public void cancelSession(String sessionId) throws RemoteException {
        try {
            Session session = sessionRepository.findById(sessionId);

            if (session == null) {
                throw new RemoteException("Session not found: " + sessionId);
            }

            // Use State Pattern to cancel
            session.cancel();
            sessionRepository.update(session);

            System.out.println("✓ [RMI] Session cancelled: " + sessionId);

        } catch (Exception e) {
            System.err.println("✗ [RMI] Failed to cancel session: " + e.getMessage());
            throw new RemoteException("Failed to cancel session", e);
        }
    }

    @Override
    public void rescheduleSession(String sessionId, Date newDate) throws RemoteException {
        try {
            Session session = sessionRepository.findById(sessionId);

            if (session == null) {
                throw new RemoteException("Session not found: " + sessionId);
            }

            // Use State Pattern to reschedule
            session.reschedule(newDate);
            sessionRepository.update(session);

            System.out.println("✓ [RMI] Session rescheduled: " + sessionId);

        } catch (Exception e) {
            System.err.println("✗ [RMI] Failed to reschedule session: " + e.getMessage());
            throw new RemoteException("Failed to reschedule session", e);
        }
    }

    @Override
    public Session findSessionById(String sessionId) throws RemoteException {
        try {
            return sessionRepository.findById(sessionId);
        } catch (Exception e) {
            throw new RemoteException("Failed to find session", e);
        }
    }

    @Override
    public List<Session> getAllSessions() throws RemoteException {
        try {
            return sessionRepository.findAll();
        } catch (Exception e) {
            throw new RemoteException("Failed to get all sessions", e);
        }
    }

    @Override
    public List<Session> getSessionsByMemberId(String memberId) throws RemoteException {
        try {
            return sessionRepository.findByMemberId(memberId);
        } catch (Exception e) {
            throw new RemoteException("Failed to get sessions by member", e);
        }
    }

    @Override
    public List<Session> getSessionsByTrainerId(String trainerId) throws RemoteException {
        try {
            List<Session> sessions = sessionRepository.findAll();
            sessions.removeIf(s -> !s.getTrainerId().equals(trainerId));
            return sessions;
        } catch (Exception e) {
            throw new RemoteException("Failed to get sessions by trainer", e);
        }
    }
}