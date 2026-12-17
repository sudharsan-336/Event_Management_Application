package com.practice.demo_project1.dto.response;

public record OrganizerResponseDto(Long id, String name, String email, String organization,
                                    Long eventId, String eventTitle) {}
