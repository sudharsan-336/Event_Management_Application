package com.practice.demo_project1.service;

import com.practice.demo_project1.dto.request.AttendeeRequestDto;
import com.practice.demo_project1.dto.response.*;
import org.springframework.data.domain.Page;
import java.util.List;

public interface AttendeeService {
    AttendeeResponseDto addAttendee(AttendeeRequestDto request);

    List<AttendeeResponseDto> getAllAttendees();

    AttendeeResponseDto getAttendeeById(Long id);

    AttendeeResponseDto updateAttendee(Long id, AttendeeRequestDto request);

    void deleteAttendee(Long id);

    List<EventResponseDto> getEventByAttendee(Long attendeeId);

    AttendeeResponseDto getAttendeeByContact(String contact);

    Page<AttendeeResponseDto> getAttendeeByPaginationAndSorting(int page, int size, String sortBy, String direction);

    void addAttendeeToVenue(Long attendeeId, Long venueId);
}
