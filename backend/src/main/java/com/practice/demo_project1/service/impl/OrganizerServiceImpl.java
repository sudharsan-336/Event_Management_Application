package com.practice.demo_project1.service.impl;

import com.practice.demo_project1.dto.request.OrganizerRequestDto;
import com.practice.demo_project1.dto.response.OrganizerResponseDto;
import com.practice.demo_project1.entity.*;
import com.practice.demo_project1.exception.ResourceNotFoundException;
import com.practice.demo_project1.repository.*;
import com.practice.demo_project1.service.OrganizerService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class OrganizerServiceImpl implements OrganizerService {
    private final OrganizerRepository organizerRepository;
    private final EventRepository eventRepository;
    private Organizer find(Long id) {
        return organizerRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Organizer not found: " + id));
    }
    private OrganizerResponseDto map(Organizer o) {
        return new OrganizerResponseDto(o.getId(), o.getName(), o.getEmail(), o.getOrganization(),
            o.getEvent() == null ? null : o.getEvent().getId(),
            o.getEvent() == null ? null : o.getEvent().getTitle());
    }
    public OrganizerResponseDto addOrganizer(OrganizerRequestDto r) {
        Event e = eventRepository.findById(r.eventId())
            .orElseThrow(() -> new ResourceNotFoundException("Event not found: " + r.eventId()));
        Organizer o = new Organizer();
        o.setName(r.name()); o.setEmail(r.email()); o.setOrganization(r.organization()); o.setEvent(e);
        e.getOrganizers().add(o);
        return map(organizerRepository.save(o));
    }
    public List<OrganizerResponseDto> getAllOrganizers() { return organizerRepository.findAll().stream().map(this::map).toList(); }
    public OrganizerResponseDto getOrganizerById(Long id) { return map(find(id)); }
    public void deleteOrganizer(Long id) {
        Organizer o = find(id);
        if (o.getEvent() != null) o.getEvent().getOrganizers().remove(o);
        organizerRepository.delete(o);
    }
    public Page<OrganizerResponseDto> getOrganizerByPaginationAndSorting(int page, int size, String sortBy, String direction) {
        if (page < 0 || size < 1 || size > 100) throw new IllegalArgumentException("Page must be >= 0 and size must be between 1 and 100");
        Sort sort = "desc".equalsIgnoreCase(direction) ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        return organizerRepository.findAll(PageRequest.of(page, size, sort)).map(this::map);
    }
}
