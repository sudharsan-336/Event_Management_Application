package com.practice.demo_project1.controller;

import com.practice.demo_project1.dto.request.OrganizerRequestDto;
import com.practice.demo_project1.dto.response.OrganizerResponseDto;
import com.practice.demo_project1.service.OrganizerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/organizers")
@RequiredArgsConstructor
public class OrganizerController {
    private final OrganizerService service;

    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public OrganizerResponseDto create(@Valid @RequestBody OrganizerRequestDto request) { return service.addOrganizer(request); }

    @GetMapping
    public List<OrganizerResponseDto> all() { return service.getAllOrganizers(); }

    @GetMapping("/{id}")
    public OrganizerResponseDto byId(@PathVariable Long id) { return service.getOrganizerById(id); }

    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { service.deleteOrganizer(id); }

    @GetMapping("/pagination")
    public Page<OrganizerResponseDto> pagination(@RequestParam(defaultValue="0") int page,
        @RequestParam(defaultValue="10") int size, @RequestParam(defaultValue="name") String sortBy,
        @RequestParam(defaultValue="asc") String direction) {
        return service.getOrganizerByPaginationAndSorting(page, size, sortBy, direction);
    }
}
