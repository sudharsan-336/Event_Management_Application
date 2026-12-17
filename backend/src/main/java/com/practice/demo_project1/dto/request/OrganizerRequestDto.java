package com.practice.demo_project1.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record OrganizerRequestDto(
    @NotBlank String name,
    @NotBlank @Email String email,
    @NotBlank String organization,
    @NotNull Long eventId
) {}
