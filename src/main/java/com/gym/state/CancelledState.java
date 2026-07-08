package com.gym.state;

import com.gym.model.Session;
import java.util.Date;

public class CancelledState implements SessionState {
    
    @Override
    public void markCompleted(Session session) {
        throw new IllegalStateException("Cannot complete a cancelled session");
    }
    
    @Override
    public void cancel(Session session) {
        System.out.println("Session is already cancelled");
    }
    
    @Override
    public void reschedule(Session session, Date newDateTime) {
        throw new IllegalStateException("Cannot reschedule a cancelled session");
    }
    
    @Override
    public String getStateName() {
        return "CANCELLED";
    }
}
