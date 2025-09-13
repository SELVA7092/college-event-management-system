package com.SpringBoot.StudentManagement.Controller;

import com.SpringBoot.StudentManagement.Model.Event;
import com.SpringBoot.StudentManagement.Services.EventService;
import com.SpringBoot.StudentManagement.Services.StudentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/staff")
@RequiredArgsConstructor
@Slf4j
public class StaffController {

    private final StudentService service;
    private final EventService eventService;

    // Get logged-in staff details
    @GetMapping("/getUserDetails")
    public ResponseEntity<Map<String, Object>> getStaff() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        log.info("Fetching details for staff: {}", email);
        return service.getUserService(email);
    }

    // Save event
    @PostMapping("/saveEvent")
    public ResponseEntity<String> saveEvent(@RequestBody Event event) {
        try {
            String email = SecurityContextHolder.getContext().getAuthentication().getName();
            event.setOrganizer(email);
            eventService.saveEvent(event);
            log.info("Event created by {}: {}", email, event.getTitle());
            return ResponseEntity.ok("Event saved successfully ✅");
        } catch (Exception e) {
            log.error("Error saving event:", e);
            return ResponseEntity.status(500).body("Failed to save event ❌");
        }
    }

    // Get all events
    @GetMapping("/getEvents")
    public ResponseEntity<List<Event>> getEvents() {
        List<Event> events = eventService.getAllEvents();
        return ResponseEntity.ok(events);
    }

    // Delete event
    @DeleteMapping("/deleteEvent/{id}")
    public ResponseEntity<String> deleteEvent(@PathVariable Long id) {
        try {
            eventService.deleteEvent(id);
            return ResponseEntity.ok("Event deleted successfully ✅");
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Failed to delete event ❌");
        }
    }

    // Update event
    @PutMapping("/updateEvent/{id}")
    public ResponseEntity<String> updateEvent(@PathVariable Long id, @RequestBody Event updatedEvent) {
        try {
            eventService.updateEvent(id, updatedEvent);
            return ResponseEntity.ok("Event updated successfully ✅");
        } catch (Exception e) {
            return ResponseEntity.status(404).body(e.getMessage());
        }
    }
}
