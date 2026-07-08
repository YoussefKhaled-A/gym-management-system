package com.gym.server;

import com.gym.model.Attendance;
import com.gym.model.AttendanceType;
import com.gym.repository.AttendanceRepository;
import com.gym.rmi.AttendanceServiceInterface;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.Date;
import java.util.List;

/**
 * Server-side implementation of AttendanceService for RMI
 */
public class AttendanceServiceRMI extends UnicastRemoteObject implements AttendanceServiceInterface {
    
    private AttendanceRepository attendanceRepository;
    
    /**
     * Constructor - MUST throw RemoteException
     */
    public AttendanceServiceRMI() throws RemoteException {
        super(); // Call UnicastRemoteObject constructor - REQUIRED!
        
        this.attendanceRepository = new AttendanceRepository();
        
        System.out.println("✓ AttendanceServiceRMI initialized");
    }
    
    @Override
    public Attendance checkIn(String memberId) throws RemoteException {
        try {
            // Create general check-in attendance
            Attendance attendance = new Attendance();
            attendance.setMemberId(memberId);
            attendance.setType(AttendanceType.GENERAL_CHECKIN);
            attendance.setCheckInTime(new Date());
            attendance.setDate(new Date());
            
            attendanceRepository.save(attendance);
            
            System.out.println("✓ [RMI] Member checked in: " + memberId);
            
            return attendance;
            
        } catch (Exception e) {
            System.err.println("✗ [RMI] Failed to check in: " + e.getMessage());
            throw new RemoteException("Failed to check in member", e);
        }
    }
    
    @Override
    public void checkOut(String attendanceId) throws RemoteException {
        try {
            Attendance attendance = attendanceRepository.findById(attendanceId);
            
            if (attendance == null) {
                throw new RemoteException("Attendance record not found: " + attendanceId);
            }
            
            attendance.setCheckOutTime(new Date());
            attendanceRepository.update(attendance);
            
            System.out.println("✓ [RMI] Member checked out: " + attendanceId);
            
        } catch (Exception e) {
            System.err.println("✗ [RMI] Failed to check out: " + e.getMessage());
            throw new RemoteException("Failed to check out member", e);
        }
    }
    
    @Override
    public Attendance recordSessionAttendance(String memberId, String sessionId) throws RemoteException {
        try {
            // Create session-based attendance
            Attendance attendance = new Attendance();
            attendance.setMemberId(memberId);
            attendance.setSessionId(sessionId);
            attendance.setType(AttendanceType.SESSION_BASED);
            attendance.setCheckInTime(new Date());
            attendance.setDate(new Date());
            
            attendanceRepository.save(attendance);
            
            System.out.println("✓ [RMI] Session attendance recorded for member: " + memberId);
            
            return attendance;
            
        } catch (Exception e) {
            System.err.println("✗ [RMI] Failed to record session attendance: " + e.getMessage());
            throw new RemoteException("Failed to record session attendance", e);
        }
    }
    
    @Override
    public Attendance findAttendanceById(String attendanceId) throws RemoteException {
        try {
            return attendanceRepository.findById(attendanceId);
        } catch (Exception e) {
            throw new RemoteException("Failed to find attendance", e);
        }
    }
    
    @Override
    public List<Attendance> getAllAttendances() throws RemoteException {
        try {
            return attendanceRepository.findAll();
        } catch (Exception e) {
            throw new RemoteException("Failed to get all attendances", e);
        }
    }
    
    @Override
    public List<Attendance> getAttendancesByMemberId(String memberId) throws RemoteException {
        try {
            return attendanceRepository.findByMemberId(memberId);
        } catch (Exception e) {
            throw new RemoteException("Failed to get attendances by member", e);
        }
    }
    
    @Override
    public List<Attendance> getAttendancesBySessionId(String sessionId) throws RemoteException {
        try {
            return attendanceRepository.findBySessionId(sessionId);
        } catch (Exception e) {
            throw new RemoteException("Failed to get attendances by session", e);
        }
    }
}
