package com.practice.demo_project1.service;

import com.practice.demo_project1.dto.request.OrganizerRequestDto;
import com.practice.demo_project1.dto.response.OrganizerResponseDto;
import org.springframework.data.domain.Page;
import java.util.List;

public interface OrganizerService {
    OrganizerResponseDto addOrganizer(OrganizerRequestDto request);
    List<OrganizerResponseDto> getAllOrganizers();
    OrganizerResponseDto getOrganizerById(Long id);
    void deleteOrganizer(Long id);
    Page<OrganizerResponseDto> getOrganizerByPaginationAndSorting(int page, int size, String sortBy, String direction);
}
