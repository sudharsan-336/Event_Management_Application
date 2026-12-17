package com.practice.demo_project1.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public record EventRequestDto(
    @NotBlank String title,
    @NotNull LocalDate eventDate,
    @NotBlank String description,
    Long venueId
) {}
