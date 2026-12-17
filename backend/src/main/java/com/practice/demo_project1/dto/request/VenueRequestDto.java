package com.practice.demo_project1.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record VenueRequestDto(
    @NotBlank String name,
    @NotBlank String location,
    @NotNull @Positive Integer capacity
) {}
