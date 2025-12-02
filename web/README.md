# Calendar Application - Web UI

A modern, beautiful web-based calendar application built with HTML, CSS, and JavaScript.

## 🚀 Quick Start

Simply open `index.html` in your web browser!

```bash
# Option 1: Open directly
open index.html

# Option 2: Start a simple HTTP server (recommended)
python3 -m http.server 8000
# Then visit: http://localhost:8000
```

## ✨ Features

### All Required Features
- ✅ **Add Events** - Create events with title, date, start time, and end time
- ✅ **Overlap Prevention** - Automatically prevents double-booking
- ✅ **Today's Events** - View all events scheduled for today
- ✅ **Remaining Events** - See what's left in your day
- ✅ **Specific Day** - View events for any date
- ✅ **Find Available Slot** - Smart algorithm finds free time slots

### Additional Features
- ✅ **Beautiful Modern UI** - Gradient design with smooth animations
- ✅ **Responsive Design** - Works on desktop, tablet, and mobile
- ✅ **Real-time Statistics** - See total, today's, and upcoming events at a glance
- ✅ **Local Storage** - Events persist between sessions
- ✅ **Delete Events** - Remove individual events
- ✅ **Form Validation** - Comprehensive input validation
- ✅ **User Feedback** - Clear success/error messages

## 🎨 User Interface

### Main Sections

1. **Add New Event**
   - Enter event title
   - Select date (defaults to today)
   - Set start and end times
   - Instant validation and feedback

2. **View Events**
   - Four quick-access buttons:
     - Today's Events
     - Remaining Today
     - Specific Day (with date picker)
     - All Events

3. **Find Available Slot**
   - Set desired duration in minutes
   - Choose date to search
   - Optional business hours (start/end time)
   - Shows next available time slot

4. **Statistics Dashboard**
   - Total events count
   - Today's events count
   - Upcoming events count
   - Clear all events button

## 💡 How to Use

### Adding an Event

1. Fill in the event title
2. Select the date (defaults to today)
3. Choose start time
4. Choose end time
5. Click "Add Event"
6. See success message or overlap warning

### Viewing Events

- Click any of the view buttons
- Events display in a scrollable list
- Each event shows:
  - Title
  - Time range
  - Date
  - Delete button

### Finding Free Time

1. Enter duration needed (in minutes)
2. Select date to search
3. Set business hours (optional)
4. Click "Find Slot"
5. See the next available time slot

### Managing Events

- **Delete**: Click delete button on any event
- **Clear All**: Use the "Clear All Events" button (with confirmation)
- **Data**: Automatically saved to browser's localStorage

## 🎯 Technical Details

### Technologies Used
- **HTML5** - Semantic structure
- **CSS3** - Modern styling with gradients, animations
- **JavaScript (ES6+)** - All logic and functionality
- **localStorage** - Data persistence

### Key Features

#### Overlap Detection Algorithm
```javascript
// Checks if events overlap using interval comparison
// Event A overlaps Event B if:
// A.start < B.end AND A.end > B.start
```

#### Available Slot Finding Algorithm
1. Sort events by start time
2. Check gap before first event
3. Check gaps between consecutive events
4. Check gap after last event
5. Return first slot that fits duration

#### Data Persistence
- Events stored in browser's localStorage
- JSON serialization for storage
- Automatic save on any change
- Survives browser restarts

### Browser Compatibility
- ✅ Chrome/Edge (recommended)
- ✅ Firefox
- ✅ Safari
- ✅ Opera
- ⚠️ IE11 (limited support)

## 📱 Responsive Design

The application automatically adapts to different screen sizes:

- **Desktop** (> 768px): Multi-column layout
- **Tablet** (768px - 480px): Adjusted columns
- **Mobile** (< 480px): Single column, stacked layout

## 🎨 Color Scheme

- **Primary**: Purple gradient (#667eea → #764ba2)
- **Success**: Green (#d4edda)
- **Error**: Red (#f8d7da)
- **Info**: Blue (#d1ecf1)
- **Background**: White cards on gradient background

## 🔒 Security

- Input sanitization to prevent XSS attacks
- HTML escaping for user-generated content
- No server-side code (100% client-side)
- Data stored only locally in your browser

## 📦 File Structure

```
web/
├── index.html       # Main HTML structure
├── styles.css       # All styling and animations
├── calendar.js      # Calendar logic and functionality
└── README.md        # This file
```

## 🚀 Deployment

### Local Usage
Just open `index.html` in a browser!

### Simple HTTP Server
```bash
# Python 3
python3 -m http.server 8000

# Python 2
python -m SimpleHTTPServer 8000

# Node.js (with http-server)
npx http-server

# PHP
php -S localhost:8000
```

### Deploy to Web
Upload the `web` folder to any static hosting:
- GitHub Pages
- Netlify
- Vercel
- Firebase Hosting
- AWS S3
- Any web server

## 💾 Data Management

### Export Data
Open browser console and run:
```javascript
localStorage.getItem('calendarEvents')
```

### Import Data
Open browser console and run:
```javascript
localStorage.setItem('calendarEvents', 'YOUR_JSON_DATA')
location.reload()
```

### Clear Data
- Use "Clear All Events" button, OR
- Open browser console and run:
  ```javascript
  localStorage.removeItem('calendarEvents')
  location.reload()
  ```

## 🐛 Troubleshooting

### Events not saving?
- Check if localStorage is enabled in your browser
- Make sure you're not in private/incognito mode
- Check browser console for errors

### Date picker not working?
- Update to a modern browser
- HTML5 date input may not be supported in older browsers

### Styling issues?
- Clear browser cache
- Ensure all three files (HTML, CSS, JS) are in same folder

## 🎓 Learning Outcomes

This project demonstrates:
- Modern HTML5 features
- CSS3 animations and gradients
- ES6+ JavaScript (classes, arrow functions, template literals)
- DOM manipulation
- Event handling
- LocalStorage API
- Responsive design
- Algorithm implementation (overlap detection, slot finding)
- User experience design

## 📈 Future Enhancements

Potential improvements:
- Drag-and-drop event editing
- Calendar month view
- Color-coded event categories
- Export to iCal/Google Calendar
- Recurring events
- Event reminders with notifications
- Dark mode toggle
- Multiple calendars
- Event search and filtering
- Keyboard shortcuts

## 🌟 Highlights

- **Zero Dependencies** - Pure HTML/CSS/JS
- **Offline Capable** - Works without internet
- **Fast** - No server requests needed
- **Private** - Data stays in your browser
- **Beautiful** - Modern gradient design
- **Smooth** - Animated interactions
- **Accessible** - Works on all devices

## 📄 License

Free to use and modify.

---

**Enjoy your new calendar application!** 📅✨

