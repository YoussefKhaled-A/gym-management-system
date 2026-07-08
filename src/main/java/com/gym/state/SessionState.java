package com.gym.state;

import com.gym.model.Session;
import java.util.Date;

public interface SessionState {
    void markCompleted(Session session);
    void cancel(Session session);
    void reschedule(Session session, Date newDateTime);
    String getStateName();
}
