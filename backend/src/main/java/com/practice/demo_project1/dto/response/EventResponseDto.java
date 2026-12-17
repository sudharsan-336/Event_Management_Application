package com.practice.demo_project1.dto.response;

import java.time.LocalDate;

public record EventResponseDto(Long id, String title, LocalDate eventDate,
                               String description, Long venueId, String venueName) {}
