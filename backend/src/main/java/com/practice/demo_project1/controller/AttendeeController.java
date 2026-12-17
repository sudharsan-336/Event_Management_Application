package com.practice.demo_project1.controller;

import com.practice.demo_project1.dto.request.AttendeeRequestDto;
import com.practice.demo_project1.dto.response.*;
import com.practice.demo_project1.service.AttendeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;
// import java.util.Map;

@RestController
@RequestMapping("/api/attendees")
@RequiredArgsConstructor
public class AttendeeController {
    private final AttendeeService service;

    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public AttendeeResponseDto create(@Valid @RequestBody AttendeeRequestDto request) { return service.addAttendee(request); }

    @GetMapping
    public List<AttendeeResponseDto> all() { return service.getAllAttendees(); }

    @GetMapping("/{id}")
    public AttendeeResponseDto byId(@PathVariable Long id) { return service.getAttendeeById(id); }

    @PutMapping("/{id}")
    public AttendeeResponseDto update(@PathVariable Long id, @Valid @RequestBody AttendeeRequestDto request) { return service.updateAttendee(id, request); }

    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { service.deleteAttendee(id); }

    @GetMapping("/contact/{contact}")
    public AttendeeResponseDto byContact(@PathVariable String contact) { return service.getAttendeeByContact(contact); }

    @GetMapping("/{attendeeId}/events")
    public List<EventResponseDto> events(@PathVariable Long attendeeId) { return service.getEventByAttendee(attendeeId); }

    @PostMapping("/{attendeeId}/venues/{venueId}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void addToVenue(@PathVariable Long attendeeId, @PathVariable Long venueId) { service.addAttendeeToVenue(attendeeId, venueId); }

    @GetMapping("/pagination")
    public Page<AttendeeResponseDto> pagination(@RequestParam(defaultValue="0") int page,
        @RequestParam(defaultValue="10") int size, @RequestParam(defaultValue="name") String sortBy,
        @RequestParam(defaultValue="asc") String direction) {
        return service.getAttendeeByPaginationAndSorting(page, size, sortBy, direction);
    }
}
