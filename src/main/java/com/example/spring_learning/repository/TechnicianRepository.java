package com.example.spring_learning.repository;

import com.example.spring_learning.entity.Technician;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface TechnicianRepository extends JpaRepository<Technician, Long> {
    
    boolean existsByEmail(String email);

    Optional<Technician> findByEmail(String email);

    Page<Technician> findBySkillContainingIgnoreCaseAndAvailability(
        String skill, String availability, Pageable pageable);

    Page<Technician> findByBusiness_Email(String Email, Pageable pageable);

    
}
