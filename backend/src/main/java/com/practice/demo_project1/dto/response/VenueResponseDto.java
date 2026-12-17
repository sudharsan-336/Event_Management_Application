package com.practice.demo_project1.dto.response;

import java.util.List;

public record VenueResponseDto(Long id, String name, String location, Integer capacity,
                               List<Long> eventIds, List<Long> attendeeIds) {}
