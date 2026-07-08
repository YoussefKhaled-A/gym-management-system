# Gym Management System - Core Operation Module
## AOOSE Phase 3 - Youssef Khaled (235039)

This project contains the complete implementation of the Core Operation package including:
- State Pattern (Session states)
- Attendance tracking with session linking
- Membership management
- Workout plan management

## Project Structure
```
GymManagementSystem/
├── pom.xml                           # Maven configuration
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/gym/
│   │           ├── Main.java         # Main test program
│   │           ├── model/            # Domain models
│   │           │   ├── Session.java
│   │           │   ├── Attendance.java
│   │           │   ├── Membership.java
│   │           │   ├── WorkoutPlan.java
│   │           │   ├── SessionStatus.java (enum)
│   │           │   ├── MembershipType.java (enum)
│   │           │   ├── MembershipStatus.java (enum)
│   │           │   └── AttendanceType.java (enum)
│   │           ├── state/            # State Pattern
│   │           │   ├── SessionState.java (interface)
│   │           │   ├── BookedState.java
│   │           │   ├── CompletedState.java
│   │           │   └── CancelledState.java
│   │           ├── service/          # Business logic
│   │           │   ├── SessionService.java
│   │           │   └── AttendanceService.java
│   │           ├── repository/       # Data access (empty for now)
│   │           ├── gui/              # User interfaces (empty for now)
│   │           └── util/             # Utilities (empty for now)
│   └── test/
│       └── java/
│           └── com/gym/test/
│               └── SessionServiceTest.java  # JUnit tests
```

## How to Open in IntelliJ IDEA

### Method 1: Import Maven Project
1. Open IntelliJ IDEA
2. File → Open
3. Navigate to `GymManagementSystem` folder
4. Select the folder and click OK
5. IntelliJ will detect it's a Maven project and import it
6. Wait for Maven dependencies to download (bottom-right progress bar)

### Method 2: Import from Existing Sources
1. Open IntelliJ IDEA
2. File → New → Project from Existing Sources
3. Navigate to `GymManagementSystem` folder
4. Select "Import project from external model" → Maven
5. Click Finish
6. Wait for dependencies to download

## How to Run

### Run Main Program
1. Open `src/main/java/com/gym/Main.java`
2. Right-click anywhere in the file
3. Click "Run 'Main.main()'" (or press Shift+F10)
4. See output in Run panel at bottom
5. **TAKE SCREENSHOT** of the console output

Expected output:
```
=== Gym Management System - Core Operation Test ===

TEST 1: Booking a session
✓ Session booked: [uuid]
State: BOOKED

TEST 2: Completing the session
✓ Session marked as completed
✓ Session attendance recorded for member: M001
✓ Session completed and attendance recorded
State: COMPLETED

TEST 3: Trying to cancel completed session
✗ Error (expected): Cannot cancel a completed session

TEST 4: Book and cancel a session
✓ Session booked: [uuid]
Initial state: BOOKED
✗ Session cancelled
Final state: CANCELLED

TEST 5: Member check-in
✓ Member checked in: M001

=== All tests completed successfully! ===
```

### Run JUnit Tests
1. Open `src/test/java/com/gym/test/SessionServiceTest.java`
2. Right-click anywhere in the file
3. Click "Run 'SessionServiceTest'" (or press Ctrl+Shift+F10)
4. See test results in Test Runner panel
5. **TAKE SCREENSHOT** showing all 5 tests passed (green checkmarks)

## What's Implemented

### ✅ State Pattern (Your Main Contribution)
- `SessionState` interface
- Three concrete states: `BookedState`, `CompletedState`, `CancelledState`
- `Session` class delegates behavior to current state
- State transitions handled correctly
- Invalid operations throw `IllegalStateException`

### ✅ Core Operation Classes
- **Session**: Booking system with state management
- **Attendance**: Check-in/out with session linking (has `sessionId` attribute)
- **Membership**: Membership types and status tracking
- **WorkoutPlan**: Training plans with trainer assignment (has `trainerId` attribute)

### ✅ Service Layer
- **SessionService**: 
  - Book, complete, cancel, reschedule sessions
  - Automatically records attendance when session completed
  - Uses AttendanceService (dependency shown in code)
- **AttendanceService**:
  - General check-in/check-out
  - Session-based attendance recording
  - Links attendance to sessions via `sessionId`

### ✅ Enumerations
- `SessionStatus`: BOOKED, COMPLETED, CANCELLED
- `MembershipType`: MONTHLY, QUARTERLY, ANNUAL, DAY_PASS
- `MembershipStatus`: ACTIVE, EXPIRED, FROZEN, CANCELLED
- `AttendanceType`: GENERAL_CHECKIN, SESSION_BASED

### ✅ Testing
- 5 JUnit tests covering:
  - Booking sessions
  - Completing sessions
  - Cancelling sessions
  - Invalid state transitions
- All tests pass successfully

## Key Features Demonstrated

1. **State Pattern**: Session behavior changes based on state (BOOKED → COMPLETED → can't cancel)
2. **Service Integration**: SessionService → AttendanceService dependency
3. **Data Consistency**: Attendance linked to sessions via `sessionId`
4. **Proper Relationships**: WorkoutPlan has `trainerId`, Attendance has `sessionId`

## Screenshots Needed for Phase 3 Report

1. **IntelliJ Project Structure** (Project panel showing all packages)
2. **Main.java Console Output** (showing successful test execution)
3. **JUnit Test Results** (showing 5/5 tests passed)
4. **Session.java Code** (showing State Pattern delegation)
5. **SessionState Interface** (showing the interface definition)
6. **BookedState or CompletedState Code** (showing concrete state implementation)

## Next Steps (If Time Allows)

- Add MongoDB integration for persistence
- Create simple GUI forms
- Add MembershipService with payment integration
- Add WorkoutPlanService
- More comprehensive testing

## Dependencies

- Java 11 or higher
- Maven 3.6+
- JUnit 4.13.2
- MongoDB Driver 4.11.1 (for future use)

## Author
Youssef Khaled - 235039
Core Operation Package
AOOSE Phase 3 - December 2024
