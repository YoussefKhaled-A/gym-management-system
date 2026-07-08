package com.gym.service;

import com.gym.model.Attendance;
import com.gym.model.AttendanceType;
import com.gym.repository.AttendanceRepository;
import java.util.*;

public class AttendanceService {
    private AttendanceRepository attendanceRepository;  // ✅ Now uses MongoDB!

    public AttendanceService() {
        this.attendanceRepository = new AttendanceRepository();  // ✅ MongoDB or in-memory
    }

    public Attendance checkIn(String memberId) {
        Attendance attendance = new Attendance(memberId, AttendanceType.GENERAL_CHECKIN);
        attendanceRepository.save(attendance);  // ✅ Saved to MongoDB
        System.out.println("✓ Member checked in: " + memberId);
        return attendance;
    }

    public void checkOut(String attendanceId) {
        Attendance attendance = attendanceRepository.findById(attendanceId);  // ✅ From MongoDB
        if (attendance != null) {
            attendance.setCheckOutTime(new Date());
            attendanceRepository.update(attendance);  // ✅ Updated in MongoDB
            System.out.println("✓ Member checked out");
        }
    }

    public Attendance recordSessionAttendance(String memberId, String sessionId) {
        Attendance attendance = new Attendance(memberId, AttendanceType.SESSION_BASED);
        attendance.setSessionId(sessionId);  // ✅ Link to session
        attendanceRepository.save(attendance);  // ✅ Saved to MongoDB
        System.out.println("✓ Session attendance recorded for member: " + memberId);
        return attendance;
    }

    public Attendance findAttendanceById(String attendanceId) {
        return attendanceRepository.findById(attendanceId);  // ✅ From MongoDB
    }

    public List<Attendance> getAllAttendances() {
        return attendanceRepository.findAll();  // ✅ From MongoDB
    }

    public List<Attendance> getAttendancesByMemberId(String memberId) {
        return attendanceRepository.findByMemberId(memberId);  // ✅ From MongoDB
    }

    public List<Attendance> getAttendancesBySessionId(String sessionId) {
        return attendanceRepository.findBySessionId(sessionId);  // ✅ From MongoDB
    }
}