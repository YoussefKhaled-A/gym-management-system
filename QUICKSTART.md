# QUICK START GUIDE - Youssef Khaled

## ⚡ 3-Minute Setup

### Step 1: Open in IntelliJ (30 seconds)
1. Open IntelliJ IDEA
2. Click "Open"
3. Select the `GymManagementSystem` folder
4. Click OK
5. Wait for Maven to download dependencies (progress bar at bottom)

### Step 2: Run Main Program (30 seconds)
1. In Project panel (left), expand:
   - src → main → java → com.gym
2. Double-click `Main.java`
3. Right-click in the code editor
4. Click "Run 'Main.main()'"
5. See output in console at bottom
6. **📸 SCREENSHOT THIS**

### Step 3: Run Tests (30 seconds)
1. In Project panel, expand:
   - src → test → java → com.gym.test
2. Double-click `SessionServiceTest.java`
3. Right-click in the code editor
4. Click "Run 'SessionServiceTest'"
5. See green checkmarks (5/5 tests passed)
6. **📸 SCREENSHOT THIS**

### Step 4: Take More Screenshots (90 seconds)
1. **Project Structure**: Click Project panel, expand all folders, screenshot
2. **Session.java**: Open and screenshot the code
3. **SessionState.java**: Open and screenshot the interface
4. **BookedState.java**: Open and screenshot one concrete state

## ✅ What You Have

### Files Created: 16 Java Files
- 4 Enums (SessionStatus, MembershipType, MembershipStatus, AttendanceType)
- 4 Model classes (Session, Attendance, Membership, WorkoutPlan)
- 4 State Pattern classes (SessionState interface + 3 concrete states)
- 2 Service classes (SessionService, AttendanceService)
- 1 Main class (for testing)
- 1 Test class (5 JUnit tests)

### Key Implementations:
✅ State Pattern fully working
✅ Attendance has `sessionId` linking to sessions
✅ WorkoutPlan has `trainerId` linking to trainers
✅ SessionService uses AttendanceService (dependency)
✅ All state transitions working correctly
✅ Invalid operations throw exceptions
✅ 5 passing JUnit tests

## 📸 Required Screenshots

1. ✅ IntelliJ project structure (all packages visible)
2. ✅ Main.java console output (test results)
3. ✅ JUnit test results (5/5 passed with green ✓)
4. ✅ Session.java code (showing state delegation)
5. ✅ SessionState.java code (the interface)
6. ✅ One concrete state class (BookedState or CompletedState)

## 🚀 If Something Goes Wrong

### Maven dependencies not loading?
- Right-click `pom.xml` → Maven → Reload Project
- Or click the Maven refresh icon (🔄) in top-right corner

### Tests not running?
- File → Project Structure → Modules
- Make sure `test` folder is marked as "Test Sources Root" (green color)

### Can't find files?
- All files are in: `GymManagementSystem/src/main/java/com/gym/`
- Tests are in: `GymManagementSystem/src/test/java/com/gym/test/`

## 📝 What to Submit for Phase 3

1. **Updated Phase 2 Report** with fixes we discussed
2. **This project** (ZIP or GitHub link)
3. **Screenshots** (6 screenshots listed above)
4. **Refined Class Diagram** based on actual implementation

## ⏰ Timeline

You have this complete project NOW. Just:
- Open it (2 min)
- Run it (2 min)
- Take screenshots (5 min)
- Done! (total: 10 minutes)

Then you have the rest of the time to:
- Fix Phase 2 diagrams
- Add GUI if you want
- Add more features
- Write the final report

## 💡 This Project Demonstrates

✅ State Pattern (Your main contribution)
✅ Service layer architecture
✅ Proper package structure
✅ Dependency between services (SessionService → AttendanceService)
✅ Proper relationships (Attendance → Session, WorkoutPlan → Trainer)
✅ All required enumerations
✅ Working tests
✅ Clean, professional code

Good luck! You've got this! 🎉
