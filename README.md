# Simple Calendar Application

A calendar application for managing events and appointments with overlap detection and intelligent scheduling features.

## 🎯 **Integrated Full-Stack Application** ⭐

This is a complete **Java backend + HTML/CSS/JS frontend** integrated application!

### **Architecture**
- **Backend**: Java REST API server (Port 8080)
- **Frontend**: Modern web UI with HTML/CSS/JavaScript
- **Data**: Persisted via Java serialization
- **Communication**: RESTful APIs

### 🚀 **Quick Start - Integrated Version**

**1. Start the Java server:**
```bash
./start-server.sh
# or on Windows: start-server.bat
# or manually: java -cp src CalendarServer
```

**2. Open your browser:**
```
http://localhost:8080
```

That's it! The web UI communicates with the Java backend via REST APIs.

### **How It Works**
```
User Browser (HTML/CSS/JS)
    ↕️ HTTP/JSON
Java REST API Server
    ↕️ 
Calendar & Event Classes
    ↕️
File Storage (calendar_data_server.ser)
```

### **API Endpoints**
- `GET /api/events` - List all events
- `POST /api/events` - Add new event
- `GET /api/events/today` - Today's events
- `GET /api/events/remaining` - Remaining events
- `GET /api/events/date?date=YYYY-MM-DD` - Events for specific date
- `POST /api/slots/find` - Find available time slot
- `DELETE /api/events/clear` - Clear all events

---

## 📋 **Alternative Versions**

### 1. **Standalone Web UI** (No Java server needed)
- Uses browser localStorage instead of Java backend
- Open `web/index.html` directly in browser
- Change script in HTML from `calendar-integrated.js` to `calendar.js`

### 2. **Command-Line Java Application**
- Terminal-based interface
- Run: `./run.sh` or `java -cp src CalendarApp`
- Full documentation below ↓

---

## ☕ Java Version

A command-line calendar application for managing events and appointments with overlap detection and intelligent scheduling features.

## Features

✅ **Event Management**
- Create events with title, start time, and end time
- Automatic overlap detection prevents double-booking
- Data persistence using Java serialization

✅ **Event Listing**
- View all events for today
- View remaining events for today
- View events for any specified day

✅ **Smart Scheduling**
- Find next available time slot of specified duration
- Optional business hours constraints
- Works for today or any future date

## Requirements

- Java 8 or higher (Java 11+ recommended)
- No external dependencies

## Project Structure

```
Capegemini/
├── src/
│   ├── Event.java          # Event class
│   ├── Calendar.java       # Calendar management class
│   ├── CalendarApp.java    # Main CLI application
│   └── CalendarTest.java   # Test suite
├── compile.sh              # Compilation script (Linux/Mac)
├── compile.bat             # Compilation script (Windows)
├── run.sh                  # Run script (Linux/Mac)
├── run.bat                 # Run script (Windows)
└── README.md               # This file
```

## Installation & Setup

### Compile the Application

**On Linux/Mac:**
```bash
chmod +x compile.sh run.sh
./compile.sh
```

**On Windows:**
```cmd
compile.bat
```

**Or manually:**
```bash
cd src
javac *.java
cd ..
```

## Usage

### Running the Application

**On Linux/Mac:**
```bash
./run.sh
```

**On Windows:**
```cmd
run.bat
```

**Or manually:**
```bash
java -cp src CalendarApp
```

### Running Tests

```bash
java -cp src CalendarTest
```

### Menu Options

1. **Add new event**
   - Enter event title, date, start time, and end time
   - System automatically checks for overlaps

2. **List all events for today**
   - Shows all events scheduled for the current day

3. **List remaining events for today**
   - Shows only events that haven't finished yet

4. **List events for a specific day**
   - View events for any date

5. **Find next available time slot**
   - Specify required duration in minutes
   - Choose today or a specific date
   - Optionally constrain to business hours

6. **Clear all events**
   - Remove all events from the calendar (requires confirmation)

7. **Exit**
   - Close the application

### Date and Time Formats

- **Date format**: `yyyy-MM-dd` (e.g., `2025-12-02`)
- **Time format**: `HH:mm` (24-hour format, e.g., `14:30`)

### Example Usage

#### Adding an Event
```
Enter your choice (1-7): 1

--- Add New Event ---
Event title: Team Meeting
Date (yyyy-MM-dd): 2025-12-02
Start time (HH:mm): 10:00
End time (HH:mm): 11:00

✓ Event 'Team Meeting' added successfully!
```

#### Finding Available Slot
```
Enter your choice (1-7): 5

--- Find Next Available Time Slot ---
Required duration (minutes): 30
Search for today? (y/n): y
Limit to business hours? (y/n): y
Start hour (0-23): 9
End hour (0-23): 17

✓ Next available slot found:
  Date: 2025-12-02
  Time: 11:00 - 11:30
  Duration: 30 minutes
```

## Data Storage

Events are automatically saved to `calendar_data.ser` in the current directory using Java serialization. This file is created automatically and updated whenever you add or remove events.

## Features Details

### Overlap Detection

The application prevents scheduling conflicts by checking if a new event overlaps with existing events. Two events overlap if:
- Event A starts before Event B ends, AND
- Event A ends after Event B starts

### Available Slot Finding

The algorithm finds the next available time slot by:
1. Starting from the current time (or specified time)
2. Checking gaps before the first event
3. Checking gaps between consecutive events
4. Checking the gap after the last event
5. Respecting optional business hours constraints

## Code Structure

### Event Class (`Event.java`)
Represents a single calendar event with:
- Title, start time, and end time
- Overlap detection method
- Implements Serializable and Comparable
- String formatting for display

### Calendar Class (`Calendar.java`)
Manages all events with:
- Sorted event list (automatically maintained)
- Event creation with overlap checking
- Query methods for different time ranges
- Intelligent slot finding algorithm
- Data persistence (save/load)

### CalendarApp Class (`CalendarApp.java`)
Interactive command-line interface with:
- User-friendly menu system
- Input validation and error handling
- Formatted output for events
- All feature implementations

### CalendarTest Class (`CalendarTest.java`)
Comprehensive test suite covering:
- Event addition
- Overlap detection
- Event listing functionality
- Available slot finding
- Data persistence
- Edge cases

## Error Handling

The application handles various error scenarios:
- Invalid date/time formats
- End time before start time
- Overlapping events
- File I/O errors
- Invalid menu choices
- Invalid numeric inputs

## Design Patterns Used

- **Separation of Concerns**: Event, Calendar, and UI logic separated
- **Encapsulation**: Private fields with public methods
- **Serialization**: For data persistence
- **Streams**: For efficient list filtering and sorting
- **Comparable**: For natural event ordering

## Future Enhancements

Possible improvements:
- Event editing and deletion by ID
- Recurring events support
- Event reminders and notifications
- Multiple calendars per user
- Export to iCal/CSV formats
- Search and filter functionality
- Event categories and tags
- Color coding for event types
- Integration with external calendar services

## Testing

Run the test suite to verify all functionality:

```bash
java -cp src CalendarTest
```

The test suite covers:
- ✅ Event creation and management
- ✅ Overlap detection
- ✅ Event listing (all variants)
- ✅ Slot finding algorithm
- ✅ Data persistence
- ✅ Edge cases and error handling

## Troubleshooting

### "Class not found" error
- Make sure you've compiled the code: `javac src/*.java`
- Check that you're running from the project root directory
- Verify the classpath includes the `src` directory

### Events not saving
- Check write permissions in the current directory
- Look for `calendar_data.ser` file after adding events
- Check console for warning messages

### Date/Time parsing errors
- Ensure you're using the correct format: `yyyy-MM-dd` for dates, `HH:mm` for times
- Use 24-hour time format (e.g., 14:30 not 2:30 PM)
- No spaces in time entries

## License

Free to use and modify.

## Support

For issues or questions, please review the code comments or modify as needed.
