package com.practice.demo_project1.controller;

import com.practice.demo_project1.dto.request.EventRequestDto;
import com.practice.demo_project1.dto.response.*;
import com.practice.demo_project1.service.EventService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/events")
@RequiredArgsConstructor
public class EventController {
    private final EventService service;

    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public EventResponseDto create(@Valid @RequestBody EventRequestDto request) { return service.createEvent(request); }

    @GetMapping
    public List<EventResponseDto> all() { return service.getAllEvents(); }

    @GetMapping("/{id}")
    public EventResponseDto byId(@PathVariable Long id) { return service.getEventById(id); }

    @PutMapping("/{id}")
    public EventResponseDto update(@PathVariable Long id, @Valid @RequestBody EventRequestDto request) { return service.updateEvent(id, request); }

    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { service.deleteEvent(id); }

    @GetMapping("/{eventId}/attendees")
    public List<AttendeeResponseDto> attendees(@PathVariable Long eventId) { return service.getAttendeeByEventId(eventId); }

    @GetMapping("/organizer/{organizerId}")
    public EventResponseDto byOrganizer(@PathVariable Long organizerId) { return service.getEventByOrganizerId(organizerId); }

    @GetMapping("/pagination")
    public Page<EventResponseDto> pagination(@RequestParam(defaultValue="0") int page,
        @RequestParam(defaultValue="10") int size, @RequestParam(defaultValue="eventDate") String sortBy,
        @RequestParam(defaultValue="asc") String direction) {
        return service.getEventByPaginationAndSorting(page, size, sortBy, direction);
    }

    @GetMapping("/event/{eventId}")
    public EventResponseDto byEventId(@PathVariable Long eventId) { return service.getEventByEventId(eventId); }
}
