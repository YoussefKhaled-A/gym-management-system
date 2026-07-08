package com.gym.model;

import java.util.Date;
import java.util.UUID;
import java.io.Serializable;  // ← ADD THIS IMPORT

public class Attendance implements Serializable {  // ← ADD implements Serializable

    // ← ADD THIS LINE
    private static final long serialVersionUID = 1L;

    private String attendanceId;
    private String memberId;
    private String sessionId;
    private Date checkInTime;
    private Date checkOutTime;
    private Date date;
    private AttendanceType type;

    // Constructor
    public Attendance() {
        this.attendanceId = UUID.randomUUID().toString();
        this.checkInTime = new Date();
        this.date = new Date();
    }
    
    public Attendance(String memberId, AttendanceType type) {
        this.attendanceId = UUID.randomUUID().toString();
        this.memberId = memberId;
        this.type = type;
        this.checkInTime = new Date();
        this.date = new Date();
    }
    
    // Getters and Setters
    public String getAttendanceId() {
        return attendanceId;
    }
    
    public void setAttendanceId(String attendanceId) {
        this.attendanceId = attendanceId;
    }
    
    public String getMemberId() {
        return memberId;
    }
    
    public void setMemberId(String memberId) {
        this.memberId = memberId;
    }
    
    public String getSessionId() {
        return sessionId;
    }
    
    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }
    
    public Date getCheckInTime() {
        return checkInTime;
    }
    
    public void setCheckInTime(Date checkInTime) {
        this.checkInTime = checkInTime;
    }
    
    public Date getCheckOutTime() {
        return checkOutTime;
    }
    
    public void setCheckOutTime(Date checkOutTime) {
        this.checkOutTime = checkOutTime;
    }
    
    public Date getDate() {
        return date;
    }
    
    public void setDate(Date date) {
        this.date = date;
    }
    
    public AttendanceType getType() {
        return type;
    }
    
    public void setType(AttendanceType type) {
        this.type = type;
    }
    
    @Override
    public String toString() {
        return "Attendance{" +
                "attendanceId='" + attendanceId + '\'' +
                ", memberId='" + memberId + '\'' +
                ", sessionId='" + sessionId + '\'' +
                ", checkInTime=" + checkInTime +
                ", type=" + type +
                '}';
    }
}
