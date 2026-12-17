package com.practice.demo_project1.dto.response;

import java.util.List;

public record AttendeeResponseDto(Long id, String name, String email, String contact,
                                  List<Long> venueIds) {}
