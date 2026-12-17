package com.practice.demo_project1.service;

import com.practice.demo_project1.dto.request.VenueRequestDto;
import com.practice.demo_project1.dto.response.VenueResponseDto;
import java.util.List;

public interface VenueService {
    VenueResponseDto addVenue(VenueRequestDto request);
    List<VenueResponseDto> getAllVenues();
    VenueResponseDto getVenueById(Long id);
    VenueResponseDto updateVenue(Long id, VenueRequestDto request);
    void deleteVenue(Long id);
}
