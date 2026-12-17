package com.practice.demo_project1.controller;

import com.practice.demo_project1.dto.request.VenueRequestDto;
import com.practice.demo_project1.dto.response.VenueResponseDto;
import com.practice.demo_project1.service.VenueService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/venues")
@RequiredArgsConstructor
public class VenueController {
    private final VenueService service;

    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public VenueResponseDto create(@Valid @RequestBody VenueRequestDto request) { return service.addVenue(request); }

    @GetMapping
    public List<VenueResponseDto> all() { return service.getAllVenues(); }

    @GetMapping("/{id}")
    public VenueResponseDto byId(@PathVariable Long id) { return service.getVenueById(id); }

    @PutMapping("/{id}")
    public VenueResponseDto update(@PathVariable Long id, @Valid @RequestBody VenueRequestDto request) { return service.updateVenue(id, request); }

    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { service.deleteVenue(id); }
}
