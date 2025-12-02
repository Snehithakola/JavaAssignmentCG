import com.sun.net.httpserver.*;
import java.io.*;
import java.net.InetSocketAddress;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.*;

/**
 * Simple HTTP Server - Integrates Java Calendar with Web UI
 */
public class CalendarServer {
    
    private static Calendar calendar = new Calendar();
    private static final int PORT = 8080;
    
    public static void main(String[] args) throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(PORT), 0);
        
        // API Routes
        server.createContext("/api/events", CalendarServer::handleEvents);
        server.createContext("/api/events/today", CalendarServer::handleToday);
        server.createContext("/api/events/remaining", CalendarServer::handleRemaining);
        server.createContext("/api/events/date", CalendarServer::handleDate);
        server.createContext("/api/slots/find", CalendarServer::handleFindSlot);
        server.createContext("/api/events/clear", CalendarServer::handleClear);
        
        // Serve Web UI files
        server.createContext("/", CalendarServer::handleWebFiles);
        
        server.start();
        System.out.println("╔════════════════════════════════════════════╗");
        System.out.println("║     Calendar Server Started!               ║");
        System.out.println("║     Open: http://localhost:" + PORT + "            ║");
        System.out.println("╚════════════════════════════════════════════╝");
    }
    
    // GET all events, POST add event
    static void handleEvents(HttpExchange ex) throws IOException {
        setCors(ex);
        if ("OPTIONS".equals(ex.getRequestMethod())) { ex.sendResponseHeaders(200, -1); return; }
        
        if ("GET".equals(ex.getRequestMethod())) {
            send(ex, 200, toJson(calendar.getAllEvents()));
        } 
        else if ("POST".equals(ex.getRequestMethod())) {
            Map<String, String> data = parseJson(ex);
            LocalDateTime start = parseDateTime(data.get("date"), data.get("startTime"));
            LocalDateTime end = parseDateTime(data.get("date"), data.get("endTime"));
            
            boolean added = calendar.addEvent(data.get("title"), start, end);
            if (added) {
                send(ex, 201, "{\"success\":true,\"message\":\"Event added!\"}");
            } else {
                send(ex, 409, "{\"success\":false,\"message\":\"Event overlaps with existing event\"}");
            }
        }
    }
    
    // GET today's events
    static void handleToday(HttpExchange ex) throws IOException {
        setCors(ex);
        if ("OPTIONS".equals(ex.getRequestMethod())) { ex.sendResponseHeaders(200, -1); return; }
        send(ex, 200, toJson(calendar.getEventsForDay(LocalDate.now())));
    }
    
    // GET remaining events
    static void handleRemaining(HttpExchange ex) throws IOException {
        setCors(ex);
        if ("OPTIONS".equals(ex.getRequestMethod())) { ex.sendResponseHeaders(200, -1); return; }
        send(ex, 200, toJson(calendar.getRemainingEventsForDay(LocalDateTime.now())));
    }
    
    // GET events for specific date
    static void handleDate(HttpExchange ex) throws IOException {
        setCors(ex);
        if ("OPTIONS".equals(ex.getRequestMethod())) { ex.sendResponseHeaders(200, -1); return; }
        String query = ex.getRequestURI().getQuery();
        String dateStr = query.replace("date=", "");
        LocalDate date = LocalDate.parse(dateStr);
        send(ex, 200, toJson(calendar.getEventsForDay(date)));
    }
    
    // POST find available slot
    static void handleFindSlot(HttpExchange ex) throws IOException {
        setCors(ex);
        if ("OPTIONS".equals(ex.getRequestMethod())) { ex.sendResponseHeaders(200, -1); return; }
        
        Map<String, String> data = parseJson(ex);
        int duration = Integer.parseInt(data.get("duration"));
        LocalDate date = LocalDate.parse(data.get("date"));
        int startHour = Integer.parseInt(data.getOrDefault("startHour", "0"));
        int endHour = Integer.parseInt(data.getOrDefault("endHour", "24"));
        
        LocalDateTime[] slot = calendar.findNextAvailableSlot(duration, date, startHour, endHour);
        
        if (slot != null) {
            String json = String.format(
                "{\"success\":true,\"date\":\"%s\",\"startTime\":\"%s\",\"endTime\":\"%s\",\"duration\":%d}",
                slot[0].toLocalDate(), slot[0].toLocalTime(), slot[1].toLocalTime(), duration
            );
            send(ex, 200, json);
        } else {
            send(ex, 404, "{\"success\":false,\"message\":\"No slot available\"}");
        }
    }
    
    // DELETE clear all events
    static void handleClear(HttpExchange ex) throws IOException {
        setCors(ex);
        if ("OPTIONS".equals(ex.getRequestMethod())) { ex.sendResponseHeaders(200, -1); return; }
        calendar.clearAllEvents();
        send(ex, 200, "{\"success\":true,\"message\":\"All events cleared\"}");
    }
    
    // Serve HTML, CSS, JS files
    static void handleWebFiles(HttpExchange ex) throws IOException {
        String path = ex.getRequestURI().getPath();
        if (path.equals("/")) path = "/index.html";
        
        File file = new File("web" + path);
        if (!file.exists()) { send(ex, 404, "Not Found"); return; }
        
        String type = path.endsWith(".css") ? "text/css" : 
                      path.endsWith(".js") ? "application/javascript" : "text/html";
        
        ex.getResponseHeaders().set("Content-Type", type);
        byte[] bytes = java.nio.file.Files.readAllBytes(file.toPath());
        ex.sendResponseHeaders(200, bytes.length);
        ex.getResponseBody().write(bytes);
        ex.getResponseBody().close();
    }
    
    // Convert events list to JSON
    static String toJson(List<Event> events) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < events.size(); i++) {
            Event e = events.get(i);
            if (i > 0) sb.append(",");
            sb.append(String.format(
                "{\"title\":\"%s\",\"date\":\"%s\",\"startTime\":\"%s\",\"endTime\":\"%s\"}",
                e.getTitle(), e.getStartTime().toLocalDate(), 
                e.getStartTime().toLocalTime(), e.getEndTime().toLocalTime()
            ));
        }
        return sb.append("]").toString();
    }
    
    // Parse JSON from request body
    static Map<String, String> parseJson(HttpExchange ex) throws IOException {
        String body = new String(ex.getRequestBody().readAllBytes());
        Map<String, String> map = new HashMap<>();
        body = body.replaceAll("[{}\"]", "");
        for (String pair : body.split(",")) {
            String[] kv = pair.split(":", 2);
            if (kv.length == 2) map.put(kv[0].trim(), kv[1].trim());
        }
        return map;
    }
    
    // Parse date + time
    static LocalDateTime parseDateTime(String date, String time) {
        return LocalDateTime.of(LocalDate.parse(date), LocalTime.parse(time));
    }
    
    // Send response
    static void send(HttpExchange ex, int code, String body) throws IOException {
        ex.getResponseHeaders().set("Content-Type", "application/json");
        byte[] bytes = body.getBytes();
        ex.sendResponseHeaders(code, bytes.length);
        ex.getResponseBody().write(bytes);
        ex.getResponseBody().close();
    }
    
    // CORS headers
    static void setCors(HttpExchange ex) {
        ex.getResponseHeaders().add("Access-Control-Allow-Origin", "*");
        ex.getResponseHeaders().add("Access-Control-Allow-Methods", "GET,POST,DELETE,OPTIONS");
        ex.getResponseHeaders().add("Access-Control-Allow-Headers", "Content-Type");
    }
}

