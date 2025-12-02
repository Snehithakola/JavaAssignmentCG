import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

/**
 * Test class for Calendar Application.
 * Demonstrates all features with example usage.
 */
public class CalendarTest {
    
    public static void main(String[] args) {
        CalendarTest test = new CalendarTest();
        test.runTests();
    }
    
    public void runTests() {
        // Use a test data file
        Calendar calendar = new Calendar("test_calendar.ser");
        calendar.clearAllEvents();
        
        System.out.println("=".repeat(70));
        System.out.println("CALENDAR APPLICATION - TEST SUITE");
        System.out.println("=".repeat(70));
        
        // Test 1: Adding events
        System.out.println("\n[TEST 1] Adding Events");
        System.out.println("-".repeat(70));
        
        LocalDate today = LocalDate.now();
        LocalDateTime[] eventsToAdd = {
            LocalDateTime.of(today, LocalTime.of(9, 0)),
            LocalDateTime.of(today, LocalTime.of(9, 30)),
            LocalDateTime.of(today, LocalTime.of(11, 0)),
            LocalDateTime.of(today, LocalTime.of(12, 0)),
            LocalDateTime.of(today, LocalTime.of(13, 0)),
            LocalDateTime.of(today, LocalTime.of(14, 0)),
            LocalDateTime.of(today, LocalTime.of(15, 0)),
            LocalDateTime.of(today, LocalTime.of(16, 30))
        };
        
        String[] titles = {
            "Morning Standup", "Morning Standup",
            "Project Review", "Project Review",
            "Lunch Break", "Lunch Break",
            "Client Meeting", "Client Meeting"
        };
        
        for (int i = 0; i < eventsToAdd.length; i += 2) {
            boolean success = calendar.addEvent(titles[i], eventsToAdd[i], eventsToAdd[i + 1]);
            String status = success ? "✓ Added" : "✗ Failed (overlap)";
            System.out.printf("%s: %s (%s - %s)%n", 
                status, titles[i], 
                eventsToAdd[i].toLocalTime(), 
                eventsToAdd[i + 1].toLocalTime());
        }
        
        // Test 2: Overlap detection
        System.out.println("\n[TEST 2] Overlap Detection");
        System.out.println("-".repeat(70));
        
        LocalDateTime overlapStart = LocalDateTime.of(today, LocalTime.of(11, 30));
        LocalDateTime overlapEnd = LocalDateTime.of(today, LocalTime.of(12, 30));
        boolean success = calendar.addEvent("Overlapping Meeting", overlapStart, overlapEnd);
        
        if (!success) {
            System.out.println("✓ Overlap correctly detected and prevented");
        } else {
            System.out.println("✗ Overlap detection failed!");
        }
        
        // Test 3: List all events for the day
        System.out.println("\n[TEST 3] All Events for Today (" + today + ")");
        System.out.println("-".repeat(70));
        
        List<Event> events = calendar.getEventsForDay(today);
        for (int i = 0; i < events.size(); i++) {
            System.out.println((i + 1) + ". " + events.get(i));
        }
        
        // Test 4: List remaining events
        System.out.println("\n[TEST 4] Remaining Events (from " + LocalTime.now() + ")");
        System.out.println("-".repeat(70));
        
        List<Event> remaining = calendar.getRemainingEventsForDay(LocalDateTime.now());
        if (!remaining.isEmpty()) {
            for (int i = 0; i < remaining.size(); i++) {
                System.out.println((i + 1) + ". " + remaining.get(i));
            }
        } else {
            System.out.println("No remaining events for today");
        }
        
        // Test 5: Find next available slot
        System.out.println("\n[TEST 5] Finding Available Time Slots");
        System.out.println("-".repeat(70));
        
        int[] durations = {30, 60, 90, 120};
        for (int duration : durations) {
            LocalDateTime[] slot = calendar.findNextAvailableSlot(duration, today, 9, 18);
            
            if (slot != null) {
                System.out.printf("✓ %d min slot: %s - %s%n", 
                    duration, 
                    slot[0].toLocalTime(), 
                    slot[1].toLocalTime());
            } else {
                System.out.printf("✗ No %d min slot available%n", duration);
            }
        }
        
        // Test 6: Events for different day
        System.out.println("\n[TEST 6] Events for Tomorrow");
        System.out.println("-".repeat(70));
        
        LocalDate tomorrow = today.plusDays(1);
        calendar.addEvent(
            "Future Planning Session",
            LocalDateTime.of(tomorrow, LocalTime.of(10, 0)),
            LocalDateTime.of(tomorrow, LocalTime.of(11, 30))
        );
        
        events = calendar.getEventsForDay(tomorrow);
        for (int i = 0; i < events.size(); i++) {
            System.out.println((i + 1) + ". " + events.get(i));
        }
        
        // Test 7: Edge cases
        System.out.println("\n[TEST 7] Edge Cases");
        System.out.println("-".repeat(70));
        
        // Test back-to-back events (should not overlap)
        LocalDateTime backToBackStart = LocalDateTime.of(today, LocalTime.of(16, 30));
        LocalDateTime backToBackEnd = LocalDateTime.of(today, LocalTime.of(17, 0));
        success = calendar.addEvent("Back-to-back Meeting", backToBackStart, backToBackEnd);
        System.out.println("✓ Back-to-back event added: " + success);
        
        // Test invalid time range
        try {
            Event invalidEvent = new Event("Invalid", 
                LocalDateTime.of(today, LocalTime.of(15, 0)), 
                LocalDateTime.of(today, LocalTime.of(14, 0)));
            System.out.println("✗ Failed to catch invalid time range");
        } catch (IllegalArgumentException e) {
            System.out.println("✓ Invalid time range correctly rejected");
        }
        
        // Test 8: Data persistence
        System.out.println("\n[TEST 8] Data Persistence");
        System.out.println("-".repeat(70));
        
        int eventCount = calendar.getAllEvents().size();
        System.out.println("Events in memory: " + eventCount);
        
        // Create new calendar instance (should load from file)
        Calendar newCalendar = new Calendar("test_calendar.ser");
        int loadedCount = newCalendar.getAllEvents().size();
        
        if (eventCount == loadedCount) {
            System.out.println("✓ Successfully loaded " + loadedCount + " events from file");
        } else {
            System.out.println("✗ Persistence failed: " + eventCount + " saved, " + loadedCount + " loaded");
        }
        
        // Test 9: Summary
        System.out.println("\n[TEST 9] Calendar Summary");
        System.out.println("-".repeat(70));
        
        List<Event> allEvents = calendar.getAllEvents();
        System.out.println("Total events: " + allEvents.size());
        
        if (!allEvents.isEmpty()) {
            Event earliest = allEvents.stream()
                .min((e1, e2) -> e1.getStartTime().compareTo(e2.getStartTime()))
                .get();
            Event latest = allEvents.stream()
                .max((e1, e2) -> e1.getEndTime().compareTo(e2.getEndTime()))
                .get();
            
            System.out.println("Earliest event: " + earliest.getTitle() + " on " + earliest.getStartTime());
            System.out.println("Latest event: " + latest.getTitle() + " ending " + latest.getEndTime());
        }
        
        // Cleanup
        System.out.println("\n[CLEANUP]");
        System.out.println("-".repeat(70));
        calendar.clearAllEvents();
        System.out.println("✓ Test data cleaned up");
        
        System.out.println("\n" + "=".repeat(70));
        System.out.println("TEST SUITE COMPLETED");
        System.out.println("=".repeat(70));
    }
}

