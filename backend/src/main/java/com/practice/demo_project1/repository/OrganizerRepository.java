package com.practice.demo_project1.repository;

import com.practice.demo_project1.entity.Organizer;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface OrganizerRepository extends JpaRepository<Organizer, Long> {
    List<Organizer> findByEventId(Long eventId);
}
