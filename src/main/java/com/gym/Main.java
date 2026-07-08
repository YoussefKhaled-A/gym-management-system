package com.gym;

import com.gym.model.Session;
import com.gym.service.SessionService;
import com.gym.service.AttendanceService;
import java.util.Date;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Gym Management System - Core Operation Test ===\n");
        
        SessionService sessionService = new SessionService();
        AttendanceService attendanceService = new AttendanceService();
        
        // Test 1: Book a session
        System.out.println("TEST 1: Booking a session");
        Session session1 = sessionService.bookSession("M001", "T001", new Date(), "10:00", "11:00");
        System.out.println("State: " + session1.getStateName());
        System.out.println();
        
        // Test 2: Mark session as completed
        System.out.println("TEST 2: Completing the session");
        sessionService.markSessionCompleted(session1.getSessionId());
        System.out.println("State: " + session1.getStateName());
        System.out.println();
        
        // Test 3: Try to cancel completed session (should fail)
        System.out.println("TEST 3: Trying to cancel completed session");
        try {
            sessionService.cancelSession(session1.getSessionId());
        } catch (IllegalStateException e) {
            System.out.println("✗ Error (expected): " + e.getMessage());
        }
        System.out.println();
        
        // Test 4: Book and cancel a session
        System.out.println("TEST 4: Book and cancel a session");
        Session session2 = sessionService.bookSession("M002", "T002", new Date(), "14:00", "15:00");
        System.out.println("Initial state: " + session2.getStateName());
        sessionService.cancelSession(session2.getSessionId());
        System.out.println("Final state: " + session2.getStateName());
        System.out.println();
        
        // Test 5: Check-in member
        System.out.println("TEST 5: Member check-in");
        attendanceService.checkIn("M001");
        System.out.println();
        
        System.out.println("=== All tests completed successfully! ===");
    }
}
