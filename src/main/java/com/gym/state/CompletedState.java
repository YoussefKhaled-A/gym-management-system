package com.gym.state;

import com.gym.model.Session;
import java.util.Date;

public class CompletedState implements SessionState {
    
    @Override
    public void markCompleted(Session session) {
        throw new IllegalStateException("Session is already completed");
    }
    
    @Override
    public void cancel(Session session) {
        throw new IllegalStateException("Cannot cancel a completed session");
    }
    
    @Override
    public void reschedule(Session session, Date newDateTime) {
        throw new IllegalStateException("Cannot reschedule a completed session");
    }
    
    @Override
    public String getStateName() {
        return "COMPLETED";
    }
}
