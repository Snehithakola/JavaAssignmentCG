import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.io.*;

/**
 * Manages calendar events with overlap detection and scheduling features.
 */
public class Calendar {
    private List<Event> events;
    private String dataFile;
    
    /**
     * Creates a new Calendar with default data file.
     */
    public Calendar() {
        this("calendar_data.ser");
    }
    
    /**
     * Creates a new Calendar with specified data file.
     * 
     * @param dataFile Path to data file for persistence
     */
    public Calendar(String dataFile) {
        this.dataFile = dataFile;
        this.events = new ArrayList<>();
        loadEvents();
    }
    
    /**
     * Adds a new event to the calendar.
     * 
     * @param title Event title
     * @param startTime Start time of the event
     * @param endTime End time of the event
     * @return true if event was added successfully, false if it overlaps
     */
    public boolean addEvent(String title, LocalDateTime startTime, LocalDateTime endTime) {
        Event newEvent = new Event(title, startTime, endTime);
        
        // Check for overlaps
        for (Event event : events) {
            if (newEvent.overlapsWith(event)) {
                return false;
            }
        }
        
        events.add(newEvent);
        Collections.sort(events);
        saveEvents();
        return true;
    }
    
    /**
     * Gets all events for a specific day.
     * 
     * @param date The date to query
     * @return List of events for the specified day, sorted by start time
     */
    public List<Event> getEventsForDay(LocalDate date) {
        return events.stream()
            .filter(event -> event.getStartTime().toLocalDate().equals(date))
            .sorted()
            .collect(Collectors.toList());
    }
    
    /**
     * Gets all remaining events for the day from the reference time onwards.
     * 
     * @param referenceTime The reference time (typically current time)
     * @return List of remaining events for the day
     */
    public List<Event> getRemainingEventsForDay(LocalDateTime referenceTime) {
        LocalDate date = referenceTime.toLocalDate();
        return events.stream()
            .filter(event -> event.getStartTime().toLocalDate().equals(date))
            .filter(event -> event.getEndTime().isAfter(referenceTime))
            .sorted()
            .collect(Collectors.toList());
    }
    
    /**
     * Finds the next available time slot of specified duration.
     * 
     * @param durationMinutes Required duration in minutes
     * @param date Date to search (null for today)
     * @param startHour Start of business hours (0-23)
     * @param endHour End of business hours (0-23)
     * @return Array of [startTime, endTime] for available slot, or null if none found
     */
    public LocalDateTime[] findNextAvailableSlot(int durationMinutes, LocalDate date, 
                                                  int startHour, int endHour) {
        if (date == null) {
            date = LocalDate.now();
        }
        
        LocalDateTime dayStart = LocalDateTime.of(date, LocalTime.of(startHour, 0));
        LocalDateTime dayEnd = LocalDateTime.of(date, LocalTime.of(endHour, 0));
        
        // If searching today, start from current time or day start, whichever is later
        LocalDateTime searchStart = dayStart;
        if (date.equals(LocalDate.now())) {
            LocalDateTime now = LocalDateTime.now();
            if (now.isAfter(dayStart)) {
                searchStart = now;
            }
        }
        
        List<Event> dayEvents = getEventsForDay(date);
        
        // If no events, first slot is available
        if (dayEvents.isEmpty()) {
            LocalDateTime slotEnd = searchStart.plusMinutes(durationMinutes);
            if (slotEnd.isBefore(dayEnd) || slotEnd.equals(dayEnd)) {
                return new LocalDateTime[]{searchStart, slotEnd};
            }
            return null;
        }
        
        // Check if there's a slot before the first event
        Event firstEvent = dayEvents.get(0);
        LocalDateTime firstSlotEnd = searchStart.plusMinutes(durationMinutes);
        if (firstSlotEnd.isBefore(firstEvent.getStartTime()) || 
            firstSlotEnd.equals(firstEvent.getStartTime())) {
            return new LocalDateTime[]{searchStart, firstSlotEnd};
        }
        
        // Check gaps between events
        for (int i = 0; i < dayEvents.size() - 1; i++) {
            LocalDateTime gapStart = dayEvents.get(i).getEndTime();
            if (searchStart.isAfter(gapStart)) {
                gapStart = searchStart;
            }
            
            LocalDateTime gapEnd = dayEvents.get(i + 1).getStartTime();
            
            if (gapStart.plusMinutes(durationMinutes).isBefore(gapEnd) ||
                gapStart.plusMinutes(durationMinutes).equals(gapEnd)) {
                return new LocalDateTime[]{gapStart, gapStart.plusMinutes(durationMinutes)};
            }
        }
        
        // Check if there's a slot after the last event
        Event lastEvent = dayEvents.get(dayEvents.size() - 1);
        LocalDateTime lastGapStart = lastEvent.getEndTime();
        if (searchStart.isAfter(lastGapStart)) {
            lastGapStart = searchStart;
        }
        
        LocalDateTime slotEnd = lastGapStart.plusMinutes(durationMinutes);
        if (slotEnd.isBefore(dayEnd) || slotEnd.equals(dayEnd)) {
            return new LocalDateTime[]{lastGapStart, slotEnd};
        }
        
        return null;
    }
    
    /**
     * Gets all events in the calendar.
     * 
     * @return List of all events
     */
    public List<Event> getAllEvents() {
        return new ArrayList<>(events);
    }
    
    /**
     * Clears all events from the calendar.
     */
    public void clearAllEvents() {
        events.clear();
        saveEvents();
    }
    
    /**
     * Saves events to file.
     */
    private void saveEvents() {
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream(dataFile))) {
            oos.writeObject(events);
        } catch (IOException e) {
            System.err.println("Warning: Could not save events to file: " + e.getMessage());
        }
    }
    
    /**
     * Loads events from file.
     */
    @SuppressWarnings("unchecked")
    private void loadEvents() {
        File file = new File(dataFile);
        if (!file.exists()) {
            return;
        }
        
        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream(dataFile))) {
            events = (List<Event>) ois.readObject();
            Collections.sort(events);
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Warning: Could not load events from file: " + e.getMessage());
            events = new ArrayList<>();
        }
    }
}

