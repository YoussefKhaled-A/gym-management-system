package com.gym.test;

import com.gym.model.Session;
import com.gym.service.SessionService;
import org.junit.Test;
import java.util.Date;
import static org.junit.Assert.*;

public class SessionServiceTest {
    
    @Test
    public void testBookSession() {
        System.out.println("Test: Book Session");
        SessionService service = new SessionService();
        
        Session session = service.bookSession("M001", "T001", new Date(), "10:00", "11:00");
        
        assertNotNull("Session should not be null", session);
        assertEquals("State should be BOOKED", "BOOKED", session.getStateName());
        System.out.println("✓ PASSED: Session booked successfully");
    }
    
    @Test
    public void testMarkSessionCompleted() {
        System.out.println("Test: Mark Session Completed");
        SessionService service = new SessionService();
        
        Session session = service.bookSession("M001", "T001", new Date(), "10:00", "11:00");
        service.markSessionCompleted(session.getSessionId());
        
        assertEquals("State should be COMPLETED", "COMPLETED", session.getStateName());
        System.out.println("✓ PASSED: Session completed successfully");
    }
    
    @Test
    public void testCancelSession() {
        System.out.println("Test: Cancel Session");
        SessionService service = new SessionService();
        
        Session session = service.bookSession("M001", "T001", new Date(), "10:00", "11:00");
        service.cancelSession(session.getSessionId());
        
        assertEquals("State should be CANCELLED", "CANCELLED", session.getStateName());
        System.out.println("✓ PASSED: Session cancelled successfully");
    }
    
    @Test(expected = IllegalStateException.class)
    public void testCannotCancelCompletedSession() {
        System.out.println("Test: Cannot Cancel Completed Session");
        SessionService service = new SessionService();
        
        Session session = service.bookSession("M001", "T001", new Date(), "10:00", "11:00");
        service.markSessionCompleted(session.getSessionId());
        service.cancelSession(session.getSessionId());
    }
    
    @Test(expected = IllegalStateException.class)
    public void testCannotCompleteAlreadyCompletedSession() {
        System.out.println("Test: Cannot Complete Already Completed Session");
        SessionService service = new SessionService();
        
        Session session = service.bookSession("M001", "T001", new Date(), "10:00", "11:00");
        service.markSessionCompleted(session.getSessionId());
        service.markSessionCompleted(session.getSessionId());
    }
}
