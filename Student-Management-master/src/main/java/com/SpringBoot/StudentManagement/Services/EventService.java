package com.SpringBoot.StudentManagement.Services;

import com.SpringBoot.StudentManagement.Model.Event;
import com.SpringBoot.StudentManagement.Repository.EventRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EventService {

    private final EventRepository eventRepository;

    public Event saveEvent(Event event) throws Exception {
        // Check if event already exists
        Optional<Event> existingEvent = eventRepository
                .findByTitleAndDateAndTime(event.getTitle(), event.getDate(), event.getTime());

        if (existingEvent.isPresent()) {
            throw new Exception("Event with same title, date, and time already exists");
        }

        return eventRepository.save(event);
    }

    public List<Event> getAllEvents() {
        return eventRepository.findAll();
    }

    public void deleteEvent(Long id) {
        eventRepository.deleteById(id);
    }

    public Event updateEvent(Long id, Event updatedEvent) throws Exception {
        Optional<Event> optionalEvent = eventRepository.findById(id);
        if (optionalEvent.isPresent()) {
            Event event = optionalEvent.get();
            event.setTitle(updatedEvent.getTitle());
            event.setDescription(updatedEvent.getDescription());
            event.setDate(updatedEvent.getDate());
            event.setTime(updatedEvent.getTime());
            event.setVenue(updatedEvent.getVenue());
            event.setRegistrationRequired(updatedEvent.isRegistrationRequired());
            return eventRepository.save(event);
        } else {
            throw new Exception("Event not found with id: " + id);
        }
    }
}
