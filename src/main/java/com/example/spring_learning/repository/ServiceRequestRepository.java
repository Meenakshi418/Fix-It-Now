package com.example.spring_learning.repository;

import com.example.spring_learning.entity.ServiceRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ServiceRequestRepository extends JpaRepository<ServiceRequest, Long>{
    
    List<ServiceRequest> findByStatus(String status);

    Page<ServiceRequest> findByStatus(String status, Pageable pageable);

    Page<ServiceRequest> findByCategoryIgnoreCase(String category, Pageable pageable);

    Page<ServiceRequest> findByCustomer_Email(String email, Pageable pageable);

    Page<ServiceRequest> findByStatusAndBusinessIsNull(String tatus, Pageable pageable);
    
}
