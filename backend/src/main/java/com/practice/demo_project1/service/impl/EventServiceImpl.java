package com.practice.demo_project1.service.impl;

import com.practice.demo_project1.dto.request.EventRequestDto;
import com.practice.demo_project1.dto.response.*;
import com.practice.demo_project1.entity.*;
import com.practice.demo_project1.exception.ResourceNotFoundException;
import com.practice.demo_project1.repository.*;
import com.practice.demo_project1.service.EventService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class EventServiceImpl implements EventService {
    private final EventRepository eventRepository;
    private final VenueRepository venueRepository;
    private final OrganizerRepository organizerRepository;

    private Event find(Long id) {
        return eventRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Event not found: " + id));
    }
    private EventResponseDto map(Event e) {
        return new EventResponseDto(e.getId(), e.getTitle(), e.getEventDate(), e.getDescription(),
            e.getVenue() == null ? null : e.getVenue().getId(),
            e.getVenue() == null ? null : e.getVenue().getName());
    }
    private AttendeeResponseDto mapAttendee(Attendee a) {
        return new AttendeeResponseDto(a.getId(), a.getName(), a.getEmail(), a.getContact(),
            a.getVenues().stream().map(Venue::getId).toList());
    }
    private void apply(Event e, EventRequestDto r) {
        e.setTitle(r.title());
        e.setEventDate(r.eventDate());
        e.setDescription(r.description());
        if (r.venueId() == null) {
            e.setVenue(null);
        } else {
            Venue v = venueRepository.findById(r.venueId())
                .orElseThrow(() -> new ResourceNotFoundException("Venue not found: " + r.venueId()));
            e.setVenue(v);
            v.getEvents().add(e);
        }
    }
    public EventResponseDto createEvent(EventRequestDto request) {
        Event e = new Event(); apply(e, request);
        return map(eventRepository.save(e));
    }
    @Transactional(readOnly = true)
    public List<EventResponseDto> getAllEvents() { return eventRepository.findAll().stream().map(this::map).toList(); }
    @Transactional(readOnly = true)
    public EventResponseDto getEventById(Long id) { return map(find(id)); }
    public EventResponseDto updateEvent(Long id, EventRequestDto request) {
        Event e = find(id); apply(e, request); return map(eventRepository.save(e));
    }
    public void deleteEvent(Long id) {
        Event e = find(id);
        for (Organizer organizer : e.getOrganizers()) organizer.setEvent(null);
        e.getOrganizers().clear();
        if (e.getVenue() != null) e.getVenue().getEvents().remove(e);
        eventRepository.delete(e);
    }
    @Transactional(readOnly = true)
    public List<AttendeeResponseDto> getAttendeeByEventId(Long eventId) {
        Event e = find(eventId);
        if (e.getVenue() == null) return List.of();
        return e.getVenue().getAttendees().stream().map(this::mapAttendee).toList();
    }
    @Transactional(readOnly = true)
    public EventResponseDto getEventByOrganizerId(Long organizerId) {
        Organizer o = organizerRepository.findById(organizerId)
            .orElseThrow(() -> new ResourceNotFoundException("Organizer not found: " + organizerId));
        if (o.getEvent() == null) throw new ResourceNotFoundException("Organizer has no event");
        return map(o.getEvent());
    }
    @Transactional(readOnly = true)
    public Page<EventResponseDto> getEventByPaginationAndSorting(int page, int size, String sortBy, String direction) {
        if (page < 0 || size < 1 || size > 100) throw new IllegalArgumentException("Page must be >= 0 and size must be between 1 and 100");
        Sort sort = "desc".equalsIgnoreCase(direction) ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        return eventRepository.findAll(PageRequest.of(page, size, sort)).map(this::map);
    }
    @Transactional(readOnly = true)
    public EventResponseDto getEventByEventId(Long eventId) { return getEventById(eventId); }
}
