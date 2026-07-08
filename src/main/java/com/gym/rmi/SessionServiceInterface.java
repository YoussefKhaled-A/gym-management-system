package com.gym.rmi;

import com.gym.model.Session;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.Date;
import java.util.List;

/**
 * Remote Interface for Session Service
 * Defines all session operations that can be called remotely
 * 
 * IMPORTANT: 
 * - Must extend Remote
 * - All methods must throw RemoteException
 * - This interface must be IDENTICAL on both client and server
 */
public interface SessionServiceInterface extends Remote {
    
    /**
     * Book a new training session
     * @return The created session with unique ID
     */
    Session bookSession(String memberId, String trainerId, Date date, 
                       String startTime, String endTime) throws RemoteException;
    
    /**
     * Complete a session (State Pattern: Booked → Completed)
     * @param sessionId The session to complete
     */
    void completeSession(String sessionId) throws RemoteException;
    
    /**
     * Cancel a session (State Pattern: Booked → Cancelled)
     * @param sessionId The session to cancel
     */
    void cancelSession(String sessionId) throws RemoteException;
    
    /**
     * Reschedule a session to a new date/time
     */
    void rescheduleSession(String sessionId, Date newDate) throws RemoteException;
    
    /**
     * Find a specific session by ID
     * @return Session object or null if not found
     */
    Session findSessionById(String sessionId) throws RemoteException;
    
    /**
     * Get all sessions in the system
     * @return List of all sessions
     */
    List<Session> getAllSessions() throws RemoteException;
    
    /**
     * Get sessions for a specific member
     * @param memberId The member ID
     * @return List of sessions for this member
     */
    List<Session> getSessionsByMemberId(String memberId) throws RemoteException;
    
    /**
     * Get sessions for a specific trainer
     * @param trainerId The trainer ID
     * @return List of sessions for this trainer
     */
    List<Session> getSessionsByTrainerId(String trainerId) throws RemoteException;
}
