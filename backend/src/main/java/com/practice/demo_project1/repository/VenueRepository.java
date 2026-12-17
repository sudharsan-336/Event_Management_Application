package com.practice.demo_project1.repository;

import com.practice.demo_project1.entity.Venue;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VenueRepository extends JpaRepository<Venue, Long> {

}
