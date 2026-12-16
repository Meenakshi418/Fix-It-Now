package com.example.spring_learning.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.spring_learning.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
    
    boolean existsByEmail(String email);

    Optional<Customer> findByEmail(String email);
    
    Page<Customer> findAll(Pageable pageable);

    List<Customer> findByNameContainingIgnoreCase(String name);

    Page<Customer> findByNameContainingIgnoreCase(String name, Pageable pageable);
}
