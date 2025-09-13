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
@RequestMapping("/student")
@RequiredArgsConstructor
@Slf4j
public class StudentController {

    private final StudentService service;

    private final EventService eventService;

    // Students can only view events
    @GetMapping("/getEvents")
    public ResponseEntity<List<Event>> getEvents() {
        List<Event> events = eventService.getAllEvents();
        return ResponseEntity.ok(events);
    }
    // Get Api for get User Details
    @GetMapping("/getUserDetails")
    public ResponseEntity<Map<String, Object>> getUser() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        log.info(email);
        return service.getUserService(email);
    }

    // Update profile
    @PutMapping("/updateProfile")
    public ResponseEntity<?> updateProfile(@RequestBody Map<String, String> payload) {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        log.info("Updating profile for: {}", email);

        try {
            service.updateUserProfile(email, payload);
            return ResponseEntity.ok(Map.of("message", "Profile updated successfully ✅"));
        } catch (Exception e) {
            log.error("Error updating profile: {}", e.getMessage());
            return ResponseEntity
                    .badRequest()
                    .body(Map.of("message", "Failed to update profile ❌"));
        }
    }

}

