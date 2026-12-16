package com.example.spring_learning.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import java.util.Optional;
import org.springframework.data.domain.Pageable;
import com.example.spring_learning.entity.Business;

public interface BusinessRepository extends JpaRepository<Business, Long> {

    Optional<Business> findByEmail(String email);

    boolean existsByEmail(String email);

    Page<Business> findByNameContainingIgnoreCase(String name, Pageable pageable);
}