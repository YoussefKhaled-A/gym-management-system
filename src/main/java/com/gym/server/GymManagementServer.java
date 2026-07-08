package com.gym.server;

import com.gym.rmi.AttendanceServiceInterface;
import com.gym.rmi.SessionServiceInterface;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

/**
 * Gym Management System - RMI Server
 * 
 * This is the MAIN SERVER CLASS for your RMI system.
 * 
 * HOW TO RUN:
 * ===========
 * 1. Make sure MongoDB is running (optional - will use in-memory if not)
 * 2. Run this class FIRST (before any clients)
 * 3. Server starts and waits for client connections
 * 4. Then run client GUIs
 * 
 * WHAT IT DOES:
 * =============
 * 1. Creates RMI Registry on port 1099
 * 2. Creates service objects (SessionService, AttendanceService)
 * 3. Registers services in the registry
 * 4. Waits for client connections
 */
public class GymManagementServer {
    
    // RMI Configuration
    private static final int RMI_PORT = 1099;
    
    // Service names (clients use these to look up services)
    public static final String SESSION_SERVICE = "SessionService";
    public static final String ATTENDANCE_SERVICE = "AttendanceService";
    
    public static void main(String[] args) {
        try {
            System.out.println("╔════════════════════════════════════════════════╗");
            System.out.println("║  GYM MANAGEMENT SYSTEM - RMI SERVER           ║");
            System.out.println("║  Phase 3: Core Operation Module               ║");
            System.out.println("╚════════════════════════════════════════════════╝");
            System.out.println();
            
            // Step 1: Create the remote service objects
            System.out.println("[1/4] Creating remote services...");
            System.out.println("    ↳ Initializing SessionService...");
            SessionServiceInterface sessionService = new SessionServiceRMI();
            
            System.out.println("    ↳ Initializing AttendanceService...");
            AttendanceServiceInterface attendanceService = new AttendanceServiceRMI();
            
            System.out.println("✓ Remote services created successfully");
            System.out.println();
            
            // Step 2: Create RMI Registry on port 1099
            System.out.println("[2/4] Starting RMI Registry on port " + RMI_PORT + "...");
            Registry registry = LocateRegistry.createRegistry(RMI_PORT);
            System.out.println("✓ RMI Registry started on port " + RMI_PORT);
            System.out.println();
            
            // Step 3: Bind services to the registry
            System.out.println("[3/4] Registering services in RMI Registry...");
            
            registry.bind(SESSION_SERVICE, sessionService);
            System.out.println("    ✓ SessionService registered as '" + SESSION_SERVICE + "'");
            
            registry.bind(ATTENDANCE_SERVICE, attendanceService);
            System.out.println("    ✓ AttendanceService registered as '" + ATTENDANCE_SERVICE + "'");
            
            System.out.println();
            
            // Step 4: Server is ready!
            System.out.println("[4/4] Server initialization complete!");
            System.out.println();
            System.out.println("╔════════════════════════════════════════════════╗");
            System.out.println("║           ✓ SERVER IS READY!                  ║");
            System.out.println("╚════════════════════════════════════════════════╝");
            System.out.println();
            
            System.out.println("Server Details:");
            System.out.println("  • Port: " + RMI_PORT);
            System.out.println("  • Services Available:");
            System.out.println("      - " + SESSION_SERVICE);
            System.out.println("      - " + ATTENDANCE_SERVICE);
            System.out.println("  • Status: Running");
            System.out.println();
            
            System.out.println("Waiting for client connections...");
            System.out.println("(Press Ctrl+C to stop the server)");
            System.out.println();
            System.out.println("────────────────────────────────────────────────");
            System.out.println();
            
            // Keep the server running indefinitely
            Thread.currentThread().join();
            
        } catch (Exception e) {
            System.err.println();
            System.err.println("╔════════════════════════════════════════════════╗");
            System.err.println("║         ✗ SERVER FAILED TO START!             ║");
            System.err.println("╚════════════════════════════════════════════════╝");
            System.err.println();
            System.err.println("Error: " + e.getMessage());
            System.err.println();
            System.err.println("Possible causes:");
            System.err.println("  1. Port " + RMI_PORT + " is already in use");
            System.err.println("  2. Another RMI server is running");
            System.err.println("  3. Firewall blocking port " + RMI_PORT);
            System.err.println();
            System.err.println("Solutions:");
            System.err.println("  1. Stop other RMI servers");
            System.err.println("  2. Change RMI_PORT to different port");
            System.err.println("  3. Check firewall settings");
            System.err.println();
            
            e.printStackTrace();
        }
    }
}
