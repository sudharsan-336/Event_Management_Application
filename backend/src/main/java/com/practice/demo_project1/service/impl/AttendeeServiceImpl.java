package com.practice.demo_project1.service.impl;

import com.practice.demo_project1.dto.request.AttendeeRequestDto;
import com.practice.demo_project1.dto.response.*;
import com.practice.demo_project1.entity.*;
import com.practice.demo_project1.exception.ResourceNotFoundException;
import com.practice.demo_project1.repository.*;
import com.practice.demo_project1.service.AttendeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.*;

@Service
@RequiredArgsConstructor
@Transactional
public class AttendeeServiceImpl implements AttendeeService {
    private final AttendeeRepository attendeeRepository;
    private final VenueRepository venueRepository;

    private Attendee find(Long id) {
        return attendeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Attendee not found: " + id));
    }

    private AttendeeResponseDto map(Attendee a) {
        return new AttendeeResponseDto(a.getId(), a.getName(), a.getEmail(), a.getContact(),
                a.getVenues().stream().map(Venue::getId).toList());
    }

    private EventResponseDto mapEvent(Event e) {
        return new EventResponseDto(e.getId(), e.getTitle(), e.getEventDate(), e.getDescription(),
                e.getVenue() == null ? null : e.getVenue().getId(),
                e.getVenue() == null ? null : e.getVenue().getName());
    }

    private void apply(Attendee a, AttendeeRequestDto r) {
        a.setName(r.name());
        a.setEmail(r.email());
        a.setContact(r.contact());
    }

    public AttendeeResponseDto addAttendee(AttendeeRequestDto r) {
        Attendee a = new Attendee();
        apply(a, r);
        return map(attendeeRepository.save(a));
    }

    public List<AttendeeResponseDto> getAllAttendees() {
        return attendeeRepository.findAll().stream().map(this::map).toList();
    }

    public AttendeeResponseDto getAttendeeById(Long id) {
        return map(find(id));
    }

    public AttendeeResponseDto updateAttendee(Long id, AttendeeRequestDto r) {
        Attendee a = find(id);
        apply(a, r);
        return map(attendeeRepository.save(a));
    }

    public void deleteAttendee(Long id) {
        Attendee a = find(id);
        for (Venue v : new HashSet<>(a.getVenues()))
            v.getAttendees().remove(a);
        a.getVenues().clear();
        attendeeRepository.delete(a);
    }

    public List<EventResponseDto> getEventByAttendee(Long attendeeId) {
        Attendee a = find(attendeeId);
        Map<Long, Event> events = new LinkedHashMap<>();
        for (Venue v : a.getVenues())
            for (Event e : v.getEvents())
                events.put(e.getId(), e);
        return events.values().stream().map(this::mapEvent).toList();
    }

    public AttendeeResponseDto getAttendeeByContact(String contact) {
        Attendee a = attendeeRepository.findByContact(contact)
                .orElseThrow(() -> new ResourceNotFoundException("Attendee not found for contact: " + contact));
        return map(a);
    }

    public Page<AttendeeResponseDto> getAttendeeByPaginationAndSorting(int page, int size, String sortBy,
            String direction) {
        if (page < 0 || size < 1 || size > 100)
            throw new IllegalArgumentException("Page must be >= 0 and size must be between 1 and 100");
        Sort sort = "desc".equalsIgnoreCase(direction) ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        return attendeeRepository.findAll(PageRequest.of(page, size, sort)).map(this::map);
    }

    public void addAttendeeToVenue(Long attendeeId, Long venueId) {
        Attendee a = find(attendeeId);
        Venue v = venueRepository.findById(venueId)
                .orElseThrow(() -> new ResourceNotFoundException("Venue not found: " + venueId));
        a.getVenues().add(v);
        v.getAttendees().add(a);
    }
}
