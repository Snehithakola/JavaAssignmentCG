import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

/**
 * Command-line interface for the Calendar Application.
 */
public class CalendarApp {
    private static final Scanner scanner = new Scanner(System.in);
    private static final DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private static final DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");
    private static final DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
    
    private Calendar calendar;
    
    public CalendarApp() {
        this.calendar = new Calendar();
    }
    
    public static void main(String[] args) {
        CalendarApp app = new CalendarApp();
        app.run();
    }
    
    /**
     * Main application loop.
     */
    public void run() {
        printHeader();
        
        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();
            
            try {
                switch (choice) {
                    case "1":
                        addNewEvent();
                        break;
                    case "2":
                        listEventsForToday();
                        break;
                    case "3":
                        listRemainingEventsForToday();
                        break;
                    case "4":
                        listEventsForSpecificDay();
                        break;
                    case "5":
                        findNextAvailableSlot();
                        break;
                    case "6":
                        clearAllEvents();
                        break;
                    case "7":
                        running = false;
                        System.out.println("\nThank you for using the Calendar Application!");
                        break;
                    default:
                        System.out.println("Invalid choice. Please enter a number between 1 and 7.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        
        scanner.close();
    }
    
    /**
     * Prints the application header.
     */
    private void printHeader() {
        System.out.println("=".repeat(60));
        System.out.println("        SIMPLE CALENDAR APPLICATION");
        System.out.println("=".repeat(60));
    }
    
    /**
     * Prints the main menu.
     */
    private void printMenu() {
        System.out.println("\nOptions:");
        System.out.println("1. Add new event");
        System.out.println("2. List all events for today");
        System.out.println("3. List remaining events for today");
        System.out.println("4. List events for a specific day");
        System.out.println("5. Find next available time slot");
        System.out.println("6. Clear all events");
        System.out.println("7. Exit");
        System.out.print("\nEnter your choice (1-7): ");
    }
    
    /**
     * Adds a new event to the calendar.
     */
    private void addNewEvent() {
        System.out.println("\n--- Add New Event ---");
        
        System.out.print("Event title: ");
        String title = scanner.nextLine().trim();
        
        if (title.isEmpty()) {
            System.out.println("Error: Title cannot be empty");
            return;
        }
        
        System.out.print("Date (YYYY-MM-DD): ");
        String dateStr = scanner.nextLine().trim();
        
        System.out.print("Start time (HH:MM): ");
        String startTimeStr = scanner.nextLine().trim();
        
        System.out.print("End time (HH:MM): ");
        String endTimeStr = scanner.nextLine().trim();
        
        try {
            LocalDate date = LocalDate.parse(dateStr, dateFormatter);
            LocalTime startTime = LocalTime.parse(startTimeStr, timeFormatter);
            LocalTime endTime = LocalTime.parse(endTimeStr, timeFormatter);
            
            LocalDateTime startDateTime = LocalDateTime.of(date, startTime);
            LocalDateTime endDateTime = LocalDateTime.of(date, endTime);
            
            if (calendar.addEvent(title, startDateTime, endDateTime)) {
                System.out.println("✓ Event '" + title + "' added successfully!");
            } else {
                System.out.println("✗ Error: This event overlaps with an existing event.");
            }
        } catch (DateTimeParseException e) {
            System.out.println("Error: Invalid date or time format.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    /**
     * Lists all events for today.
     */
    private void listEventsForToday() {
        LocalDate today = LocalDate.now();
        List<Event> events = calendar.getEventsForDay(today);
        printEvents(events, "All Events for Today (" + today.format(dateFormatter) + ")");
    }
    
    /**
     * Lists remaining events for today.
     */
    private void listRemainingEventsForToday() {
        LocalDateTime now = LocalDateTime.now();
        List<Event> events = calendar.getRemainingEventsForDay(now);
        printEvents(events, "Remaining Events for Today (" + now.toLocalDate().format(dateFormatter) + ")");
    }
    
    /**
     * Lists events for a specific day.
     */
    private void listEventsForSpecificDay() {
        System.out.println("\n--- List Events for Specific Day ---");
        System.out.print("Date (YYYY-MM-DD): ");
        String dateStr = scanner.nextLine().trim();
        
        try {
            LocalDate date = LocalDate.parse(dateStr, dateFormatter);
            List<Event> events = calendar.getEventsForDay(date);
            printEvents(events, "Events for " + dateStr);
        } catch (DateTimeParseException e) {
            System.out.println("Error: Invalid date format.");
        }
    }
    
    /**
     * Finds the next available time slot.
     */
    private void findNextAvailableSlot() {
        System.out.println("\n--- Find Next Available Time Slot ---");
        
        System.out.print("Required duration (minutes): ");
        int duration;
        try {
            duration = Integer.parseInt(scanner.nextLine().trim());
            if (duration <= 0) {
                System.out.println("Error: Duration must be positive");
                return;
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid duration");
            return;
        }
        
        System.out.print("Search for today? (y/n): ");
        String useTodayStr = scanner.nextLine().trim().toLowerCase();
        
        LocalDate date;
        if (useTodayStr.equals("y")) {
            date = LocalDate.now();
        } else {
            System.out.print("Date (YYYY-MM-DD): ");
            String dateStr = scanner.nextLine().trim();
            try {
                date = LocalDate.parse(dateStr, dateFormatter);
            } catch (DateTimeParseException e) {
                System.out.println("Error: Invalid date format.");
                return;
            }
        }
        
        System.out.print("Limit to business hours? (y/n): ");
        String useHoursStr = scanner.nextLine().trim().toLowerCase();
        
        int startHour = 0;
        int endHour = 24;
        
        if (useHoursStr.equals("y")) {
            try {
                System.out.print("Start hour (0-23): ");
                startHour = Integer.parseInt(scanner.nextLine().trim());
                
                System.out.print("End hour (0-23): ");
                endHour = Integer.parseInt(scanner.nextLine().trim());
                
                if (startHour < 0 || startHour > 23 || endHour < 0 || endHour > 24 || startHour >= endHour) {
                    System.out.println("Error: Invalid hours");
                    return;
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Invalid hour format");
                return;
            }
        }
        
        LocalDateTime[] slot = calendar.findNextAvailableSlot(duration, date, startHour, endHour);
        
        if (slot != null) {
            System.out.println("\n✓ Next available slot found:");
            System.out.println("  Date: " + slot[0].format(dateFormatter));
            System.out.println("  Time: " + slot[0].format(timeFormatter) + " - " + slot[1].format(timeFormatter));
            System.out.println("  Duration: " + duration + " minutes");
        } else {
            System.out.println("\n✗ No available slot found for the specified duration.");
        }
    }
    
    /**
     * Clears all events from the calendar.
     */
    private void clearAllEvents() {
        System.out.print("Are you sure you want to clear all events? (yes/no): ");
        String confirm = scanner.nextLine().trim().toLowerCase();
        
        if (confirm.equals("yes")) {
            calendar.clearAllEvents();
            System.out.println("✓ All events cleared.");
        } else {
            System.out.println("Operation cancelled.");
        }
    }
    
    /**
     * Prints a list of events.
     */
    private void printEvents(List<Event> events, String title) {
        System.out.println("\n" + title);
        System.out.println("=".repeat(60));
        
        if (events.isEmpty()) {
            System.out.println("No events found.");
            return;
        }
        
        for (int i = 0; i < events.size(); i++) {
            Event event = events.get(i);
            String dateStr = event.getStartTime().format(dateFormatter);
            System.out.println((i + 1) + ". [" + dateStr + "] " + event);
        }
        System.out.println();
    }
}

