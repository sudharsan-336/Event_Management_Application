package com.practice.demo_project1.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record AttendeeRequestDto(
    @NotBlank String name,
    @NotBlank @Email String email,
    @NotBlank String contact
) {}
