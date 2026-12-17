package com.practice.demo_project1.service.impl;

import com.practice.demo_project1.dto.request.VenueRequestDto;
import com.practice.demo_project1.dto.response.VenueResponseDto;
import com.practice.demo_project1.entity.*;
import com.practice.demo_project1.exception.ResourceNotFoundException;
import com.practice.demo_project1.repository.VenueRepository;
import com.practice.demo_project1.service.VenueService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class VenueServiceImpl implements VenueService {
    private final VenueRepository venueRepository;
    private Venue find(Long id) {
        return venueRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Venue not found: " + id));
    }
    private VenueResponseDto map(Venue v) {
        return new VenueResponseDto(v.getId(), v.getName(), v.getLocation(), v.getCapacity(),
            v.getEvents().stream().map(Event::getId).toList(),
            v.getAttendees().stream().map(Attendee::getId).toList());
    }
    public VenueResponseDto addVenue(VenueRequestDto r) {
        Venue v = new Venue(); apply(v, r); return map(venueRepository.save(v));
    }
    public List<VenueResponseDto> getAllVenues() { return venueRepository.findAll().stream().map(this::map).toList(); }
    public VenueResponseDto getVenueById(Long id) { return map(find(id)); }
    public VenueResponseDto updateVenue(Long id, VenueRequestDto r) {
        Venue v = find(id); apply(v, r); return map(venueRepository.save(v));
    }
    private void apply(Venue v, VenueRequestDto r) {
        v.setName(r.name()); v.setLocation(r.location()); v.setCapacity(r.capacity());
    }
    public void deleteVenue(Long id) {
        Venue v = find(id);
        if (!v.getEvents().isEmpty()) throw new IllegalArgumentException("Cannot delete a venue that is assigned to events.");
        for (Attendee a : v.getAttendees()) a.getVenues().remove(v);
        v.getAttendees().clear();
        venueRepository.delete(v);
    }
}
