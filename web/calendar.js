// Calendar App - Connected to Java Backend

const API = '/api';

class CalendarApp {
    constructor() {
        this.init();
    }

    init() {
        const today = new Date().toISOString().split('T')[0];
        document.getElementById('eventDate').value = today;
        document.getElementById('slotDate').value = today;
        
        document.getElementById('eventForm').addEventListener('submit', (e) => {
            e.preventDefault();
            this.addEvent();
        });
        
        document.getElementById('slotForm').addEventListener('submit', (e) => {
            e.preventDefault();
            this.findSlot();
        });
        
        this.updateStats();
    }

    // Add event - calls Java API
    async addEvent() {
        const title = document.getElementById('eventTitle').value.trim();
        const date = document.getElementById('eventDate').value;
        const startTime = document.getElementById('startTime').value;
        const endTime = document.getElementById('endTime').value;

        if (!title || !date || !startTime || !endTime) {
            this.showMessage('addMessage', 'Please fill all fields', 'error');
            return;
        }

        try {
            const res = await fetch(`${API}/events`, {
                method: 'POST',
                headers: {'Content-Type': 'application/json'},
                body: JSON.stringify({title, date, startTime, endTime})
            });
            const result = await res.json();
            
            if (result.success) {
                this.showMessage('addMessage', `✓ ${result.message}`, 'success');
                document.getElementById('eventForm').reset();
                document.getElementById('eventDate').value = date;
                this.updateStats();
            } else {
                this.showMessage('addMessage', `❌ ${result.message}`, 'error');
            }
        } catch (e) {
            this.showMessage('addMessage', '❌ Cannot connect to Java server', 'error');
        }
    }

    // Show today's events
    async showTodayEvents() {
        const res = await fetch(`${API}/events/today`);
        this.displayEvents(await res.json(), "Today's Events (from Java)");
    }

    // Show remaining events
    async showRemainingEvents() {
        const res = await fetch(`${API}/events/remaining`);
        this.displayEvents(await res.json(), "Remaining Events (from Java)");
    }

    // Show all events
    async showAllEvents() {
        const res = await fetch(`${API}/events`);
        this.displayEvents(await res.json(), "All Events (from Java)");
    }

    // Show specific day form
    showSpecificDayForm() {
        const form = document.getElementById('specificDayForm');
        form.style.display = form.style.display === 'none' ? 'block' : 'none';
    }

    // Show events for date
    async showEventsForDate() {
        const date = document.getElementById('specificDate').value;
        if (!date) { alert('Select a date'); return; }
        const res = await fetch(`${API}/events/date?date=${date}`);
        this.displayEvents(await res.json(), `Events for ${date} (from Java)`);
    }

    // Display events
    displayEvents(events, title) {
        document.getElementById('eventsTitle').textContent = title;
        const list = document.getElementById('eventsList');
        
        if (events.length === 0) {
            list.innerHTML = '<div class="no-events">📭 No events found</div>';
        } else {
            list.innerHTML = events.map(e => `
                <div class="event-item">
                    <div class="event-title">${e.title}</div>
                    <div class="event-time">⏰ ${e.startTime} - ${e.endTime}</div>
                    <div class="event-date">📅 ${e.date}</div>
                </div>
            `).join('');
        }
        
        document.getElementById('eventsDisplay').style.display = 'block';
    }

    closeEventsDisplay() {
        document.getElementById('eventsDisplay').style.display = 'none';
    }

    // Find slot - calls Java API
    async findSlot() {
        const duration = document.getElementById('slotDuration').value;
        const date = document.getElementById('slotDate').value;
        const startHour = document.getElementById('startHour').value;
        const endHour = document.getElementById('endHour').value;

        try {
            const res = await fetch(`${API}/slots/find`, {
                method: 'POST',
                headers: {'Content-Type': 'application/json'},
                body: JSON.stringify({duration, date, startHour, endHour})
            });
            const result = await res.json();
            
            if (result.success) {
                this.showMessage('slotMessage', 
                    `<strong>✓ Slot found (Java calculated)!</strong><br>
                    📅 ${result.date}<br>⏰ ${result.startTime} - ${result.endTime}`, 'success');
            } else {
                this.showMessage('slotMessage', '❌ No slot available', 'error');
            }
        } catch (e) {
            this.showMessage('slotMessage', '❌ Cannot connect to Java server', 'error');
        }
    }

    // Update stats from Java
    async updateStats() {
        try {
            const [all, today, remaining] = await Promise.all([
                fetch(`${API}/events`).then(r => r.json()),
                fetch(`${API}/events/today`).then(r => r.json()),
                fetch(`${API}/events/remaining`).then(r => r.json())
            ]);
            document.getElementById('totalEvents').textContent = all.length;
            document.getElementById('todayEvents').textContent = today.length;
            document.getElementById('upcomingEvents').textContent = remaining.length;
        } catch (e) { /* server not running */ }
    }

    // Clear all
    async clearAllEvents() {
        if (!confirm('Clear all events?')) return;
        await fetch(`${API}/events/clear`, {method: 'DELETE'});
        this.closeEventsDisplay();
        this.updateStats();
        alert('✓ Cleared (Java backend)');
    }

    showMessage(id, msg, type) {
        const el = document.getElementById(id);
        el.innerHTML = msg;
        el.className = `message ${type}`;
        el.style.display = 'block';
        setTimeout(() => el.style.display = 'none', 5000);
    }
}

// Init
const calendar = new CalendarApp();

// Button handlers
function showTodayEvents() { calendar.showTodayEvents(); }
function showRemainingEvents() { calendar.showRemainingEvents(); }
function showAllEvents() { calendar.showAllEvents(); }
function showSpecificDayForm() { calendar.showSpecificDayForm(); }
function showEventsForDate() { calendar.showEventsForDate(); }
function closeEventsDisplay() { calendar.closeEventsDisplay(); }
function clearAllEvents() { calendar.clearAllEvents(); }
