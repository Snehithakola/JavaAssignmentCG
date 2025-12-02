# Quick Start Guide - Calendar Application

Get started in 30 seconds!

## 🌐 Web Version (Recommended) ⭐

### Instant Start - No Installation!

```bash
cd web
open index.html
```

That's it! The calendar opens in your browser.

**Why choose Web UI?**
- ✨ Beautiful modern interface
- 📱 Works on any device
- 🚀 No compilation needed
- 💾 Auto-saves to browser
- 🎨 Visual and intuitive

### Using the Web App

1. **Add Event**: Fill the form and click "Add Event"
2. **View Events**: Click any view button (Today, Remaining, etc.)
3. **Find Slot**: Enter duration and click "Find Slot"
4. **Delete Event**: Click delete on any event

---

## ☕ Java Version (Command-Line)

### Step 1: Compile

```bash
# Linux/Mac
./compile.sh

# Windows
compile.bat

# Or manually
cd src && javac *.java && cd ..
```

### Step 2: Run

```bash
# Linux/Mac
./run.sh

# Windows
run.bat

# Or manually
java -cp src CalendarApp
```

## 📝 Quick Example (Java CLI)

1. **Add your first event** (Option 1):
   ```
   Event title: Morning Meeting
   Date (yyyy-MM-dd): 2025-12-02
   Start time (HH:mm): 09:00
   End time (HH:mm): 10:00
   ```

2. **View today's events** (Option 2)

3. **Find available slot** (Option 5):
   ```
   Duration: 30 minutes
   Search for today: y
   Business hours: y
   Start hour: 9
   End hour: 17
   ```

## 🧪 Run Tests

```bash
java -cp src CalendarTest
```

## 📚 Need More Help?

- **Web UI**: See `web/README.md`
- **Java CLI**: See main `README.md`
- **Full docs**: All features documented

## 🎯 Quick Tips

### Web Version
- Events save automatically
- Works offline
- No setup required
- Delete events individually
- See real-time statistics

### Java Version  
- Data saved to `calendar_data.ser`
- Supports all features via menu
- Can run on any OS with Java

## 🚀 Recommended: Try Web Version First!

The web interface is easier to use and more visual. Just open `web/index.html`!

