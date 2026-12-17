package com.practice.demo_project1.service;

import com.practice.demo_project1.dto.request.EventRequestDto;
import com.practice.demo_project1.dto.response.*;
import org.springframework.data.domain.Page;

import java.util.List;

public interface EventService {
    EventResponseDto createEvent(EventRequestDto request);
    List<EventResponseDto> getAllEvents();
    EventResponseDto getEventById(Long id);
    EventResponseDto updateEvent(Long id, EventRequestDto request);
    void deleteEvent(Long id);
    List<AttendeeResponseDto> getAttendeeByEventId(Long eventId);
    EventResponseDto getEventByOrganizerId(Long organizerId);
    Page<EventResponseDto> getEventByPaginationAndSorting(int page, int size, String sortBy, String direction);
    EventResponseDto getEventByEventId(Long eventId);
}
