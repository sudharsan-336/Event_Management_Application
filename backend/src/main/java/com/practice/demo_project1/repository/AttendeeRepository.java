package com.practice.demo_project1.repository;

import com.practice.demo_project1.entity.Attendee;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface AttendeeRepository extends JpaRepository<Attendee, Long> {
    Optional<Attendee> findByContact(String contact);
}
