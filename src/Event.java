import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.io.Serializable;

/**
 * Represents a calendar event with title, start time, and end time.
 */
public class Event implements Serializable, Comparable<Event> {
    private static final long serialVersionUID = 1L;
    
    private String title;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    
    /**
     * Creates a new Event.
     * 
     * @param title The event title
     * @param startTime Start time of the event
     * @param endTime End time of the event
     * @throws IllegalArgumentException if end time is before or equal to start time
     */
    public Event(String title, LocalDateTime startTime, LocalDateTime endTime) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be empty");
        }
        if (endTime.isBefore(startTime) || endTime.equals(startTime)) {
            throw new IllegalArgumentException("End time must be after start time");
        }
        
        this.title = title;
        this.startTime = startTime;
        this.endTime = endTime;
    }
    
    /**
     * Checks if this event overlaps with another event.
     * 
     * @param other Another Event object
     * @return true if events overlap, false otherwise
     */
    public boolean overlapsWith(Event other) {
        return this.startTime.isBefore(other.endTime) && 
               this.endTime.isAfter(other.startTime);
    }
    
    // Getters
    public String getTitle() {
        return title;
    }
    
    public LocalDateTime getStartTime() {
        return startTime;
    }
    
    public LocalDateTime getEndTime() {
        return endTime;
    }
    
    /**
     * Compares events by start time for sorting.
     */
    @Override
    public int compareTo(Event other) {
        return this.startTime.compareTo(other.startTime);
    }
    
    @Override
    public String toString() {
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");
        return String.format("%s (%s - %s)", 
            title, 
            startTime.format(timeFormatter), 
            endTime.format(timeFormatter));
    }
    
    /**
     * Returns a detailed string representation including the date.
     */
    public String toDetailedString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        return String.format("%s\n  Start: %s\n  End: %s", 
            title, 
            startTime.format(formatter), 
            endTime.format(formatter));
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Event event = (Event) obj;
        return title.equals(event.title) && 
               startTime.equals(event.startTime) && 
               endTime.equals(event.endTime);
    }
    
    @Override
    public int hashCode() {
        return title.hashCode() + startTime.hashCode() + endTime.hashCode();
    }
}

