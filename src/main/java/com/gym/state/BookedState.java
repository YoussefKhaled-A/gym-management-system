package com.gym.state;

import com.gym.model.Session;
import java.util.Date;

public class BookedState implements SessionState {
    
    @Override
    public void markCompleted(Session session) {
        System.out.println("✓ Session marked as completed");
        session.setState(new CompletedState());
    }
    
    @Override
    public void cancel(Session session) {
        System.out.println("✗ Session cancelled");
        session.setState(new CancelledState());
    }
    
    @Override
    public void reschedule(Session session, Date newDateTime) {
        System.out.println("↻ Session rescheduled to: " + newDateTime);
        session.setDate(newDateTime);
        // State remains BookedState
    }
    
    @Override
    public String getStateName() {
        return "BOOKED";
    }
}
