package com.gym.model;

import com.gym.state.SessionState;
import com.gym.state.BookedState;
import java.util.Date;
import java.util.UUID;
import java.io.Serializable;  // ← ADD THIS IMPORT

public class Session implements Serializable {  // ← ADD implements Serializable

    // ← ADD THIS LINE (required for Serializable)
    private static final long serialVersionUID = 1L;

    private String sessionId;
    private String memberId;
    private String trainerId;
    private Date date;
    private String startTime;
    private String endTime;
    private String location;
    private String type;

    // State field - make it transient (won't be sent over network)
    private transient SessionState state;  // ← ADD transient keyword

    // Constructor
    public Session() {
        this.sessionId = UUID.randomUUID().toString();
        this.state = new BookedState(); // Default state
    }
    
    public Session(String memberId, String trainerId, Date date, String startTime, String endTime) {
        this.sessionId = UUID.randomUUID().toString();
        this.memberId = memberId;
        this.trainerId = trainerId;
        this.date = date;
        this.startTime = startTime;
        this.endTime = endTime;
        this.state = new BookedState();
    }
    
    // State Pattern Methods - Delegate to state
    public void markCompleted() {
        state.markCompleted(this);
    }
    
    public void cancel() {
        state.cancel(this);
    }
    
    public void reschedule(Date newDateTime) {
        state.reschedule(this, newDateTime);
    }
    
    // Getters and Setters
    public String getSessionId() {
        return sessionId;
    }
    
    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }
    
    public String getMemberId() {
        return memberId;
    }
    
    public void setMemberId(String memberId) {
        this.memberId = memberId;
    }
    
    public String getTrainerId() {
        return trainerId;
    }
    
    public void setTrainerId(String trainerId) {
        this.trainerId = trainerId;
    }
    
    public Date getDate() {
        return date;
    }
    
    public void setDate(Date date) {
        this.date = date;
    }
    
    public String getStartTime() {
        return startTime;
    }
    
    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }
    
    public String getEndTime() {
        return endTime;
    }
    
    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }
    
    public String getLocation() {
        return location;
    }
    
    public void setLocation(String location) {
        this.location = location;
    }
    
    public String getType() {
        return type;
    }
    
    public void setType(String type) {
        this.type = type;
    }
    
    public SessionState getState() {
        return state;
    }
    
    public void setState(SessionState state) {
        this.state = state;
    }
    
    public String getStateName() {
        return state.getStateName();
    }
    
    @Override
    public String toString() {
        return "Session{" +
                "sessionId='" + sessionId + '\'' +
                ", memberId='" + memberId + '\'' +
                ", trainerId='" + trainerId + '\'' +
                ", date=" + date +
                ", state=" + state.getStateName() +
                '}';
    }
}
