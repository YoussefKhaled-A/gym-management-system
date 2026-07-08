package com.gym.rmi;

import com.gym.model.Attendance;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

/**
 * Remote Interface for Attendance Service
 * Defines all attendance operations that can be called remotely
 */
public interface AttendanceServiceInterface extends Remote {
    
    /**
     * Check in a member (creates general attendance record)
     * @param memberId The member checking in
     * @return Attendance record with check-in time
     */
    Attendance checkIn(String memberId) throws RemoteException;
    
    /**
     * Check out a member (updates attendance record with check-out time)
     * @param attendanceId The attendance record to update
     */
    void checkOut(String attendanceId) throws RemoteException;
    
    /**
     * Record attendance for a training session
     * @param memberId The member attending
     * @param sessionId The session they're attending
     * @return Attendance record linked to the session
     */
    Attendance recordSessionAttendance(String memberId, String sessionId) throws RemoteException;
    
    /**
     * Find a specific attendance record by ID
     * @return Attendance object or null if not found
     */
    Attendance findAttendanceById(String attendanceId) throws RemoteException;
    
    /**
     * Get all attendance records
     * @return List of all attendance records
     */
    List<Attendance> getAllAttendances() throws RemoteException;
    
    /**
     * Get attendance records for a specific member
     * @param memberId The member ID
     * @return List of attendance records for this member
     */
    List<Attendance> getAttendancesByMemberId(String memberId) throws RemoteException;
    
    /**
     * Get attendance records for a specific session
     * @param sessionId The session ID
     * @return List of attendance records for this session
     */
    List<Attendance> getAttendancesBySessionId(String sessionId) throws RemoteException;
}
