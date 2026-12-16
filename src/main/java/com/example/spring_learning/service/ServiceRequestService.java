package com.example.spring_learning.service;

import com.example.spring_learning.dto.ServiceRequestDTO;
import com.example.spring_learning.dto.ServiceRequestResponseDTO;
import com.example.spring_learning.entity.Business;
import com.example.spring_learning.entity.Customer;
import com.example.spring_learning.entity.ServiceRequest;
import com.example.spring_learning.entity.Technician;
import com.example.spring_learning.repository.BusinessRepository;
import com.example.spring_learning.repository.CustomerRepository;
import com.example.spring_learning.repository.ServiceRequestRepository;
import com.example.spring_learning.repository.TechnicianRepository;
import com.example.spring_learning.exception.ServiceRequestNotFoundException;

import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

@Service
public class ServiceRequestService{

    private final ServiceRequestRepository requestRepository;
    private final CustomerRepository customerRepository;
    private final BusinessRepository businessRepository;
    private final TechnicianRepository technicianRepository;

    public ServiceRequestService(
            ServiceRequestRepository requestRepository,
            CustomerRepository customerRepository, BusinessRepository businessRepository, TechnicianRepository technicianRepository) {
        this.requestRepository = requestRepository;
        this.customerRepository = customerRepository;
        this.businessRepository = businessRepository;
        this.technicianRepository = technicianRepository;
    }

    public ServiceRequestResponseDTO createRequest(ServiceRequestDTO dto) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        String email = authentication.getName();

        Customer customer = customerRepository.findByEmail(email)
            .orElseThrow(() ->
                new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Customer not found"));

        ServiceRequest request = new ServiceRequest();

        request.setDescription(dto.getDescription());
        request.setCategory(dto.getCategory());
        request.setProblemImage(dto.getProblemImage());
        request.setStatus("PENDING");
        request.setCreatedAt(LocalDateTime.now());
        request.setCustomer(customer);
        // request.setBusinessId(dto.getBusinessId());
        // request.setTechnicianId(dto.getTechnicianId());

        ServiceRequest saved = requestRepository.save(request);

        return convertToResponseDTO(saved);
    }


    //find request by id and verify that it belongs to the logged in user
    public ServiceRequestResponseDTO getRequestById(Long id) {

        String email = SecurityContextHolder.getContext()
                .getAuthentication().getName();

        ServiceRequest request = requestRepository.findById(id)
                .orElseThrow(() -> new ServiceRequestNotFoundException(
                        "Request not found with id: " + id));

        if (!request.getCustomer().getEmail().equals(email)) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "You cannot access another customer's request");
        }

        return convertToResponseDTO(request);
    }


    public Page<ServiceRequestResponseDTO> getAllRequests(Pageable pageable){
        return requestRepository.findAll(pageable).map(this::convertToResponseDTO);
    }


    private ServiceRequestResponseDTO convertToResponseDTO(ServiceRequest request) {
        ServiceRequestResponseDTO response = new ServiceRequestResponseDTO();

        response.setId(request.getId());
        response.setDescription(request.getDescription());
        response.setCategory(request.getCategory());
        response.setStatus(request.getStatus());
        response.setCreatedAt(request.getCreatedAt());
        response.setProblemImage(request.getProblemImage());
        response.setCustomerId(request.getCustomer().getId());
        response.setBusinessId(
              request.getBusiness() != null ? request.getBusiness().getId() : null);

        response.setTechnicianId(
                request.getTechnician() != null ? request.getTechnician().getId() : null);

        return response;
    }


    public List<ServiceRequestResponseDTO> getRequestsByStatus(String status) {
        return requestRepository.findByStatus(status)
        .stream()
        .map(this::convertToResponseDTO)
        .toList();
    }


    public Page<ServiceRequestResponseDTO> getRequestByPage(Pageable pageable, String status){
        return requestRepository.findByStatus(status, pageable)
                .map(this::convertToResponseDTO);
    }

    public Page<ServiceRequestResponseDTO> getRequestByCategory(String category, Pageable pageable){

        return requestRepository.findByCategoryIgnoreCase(category, pageable)
        .map(this::convertToResponseDTO);
    }


    public Page<ServiceRequestResponseDTO> getMyRequests(Pageable pageable) {

        String email = SecurityContextHolder.getContext()
                .getAuthentication().getName();

        return requestRepository.findByCustomer_Email(email, pageable)
                .map(this::convertToResponseDTO);
    }


    // Businesses can view requests not yet accepted by anyone
    public Page<ServiceRequestResponseDTO> getPendingRequests(Pageable pageable) {

        return requestRepository
                .findByStatusAndBusinessIsNull("PENDING", pageable)
                .map(this::convertToResponseDTO);
    }


    // Logged-in business accepts a pending request
    public ServiceRequestResponseDTO acceptRequest(Long id) {

        String email = SecurityContextHolder.getContext()
                .getAuthentication().getName();

        Business business = businessRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Business not found"));

        ServiceRequest request = requestRepository.findById(id)
                .orElseThrow(() -> new ServiceRequestNotFoundException(
                        "Request not found"));

        if (!"PENDING".equals(request.getStatus())
                || request.getBusiness() != null) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Request is no longer available");
        }

        request.setBusiness(business);
        request.setStatus("ACCEPTED");

        return convertToResponseDTO(requestRepository.save(request));
    }


    //Business assigns a technician
    public ServiceRequestResponseDTO assignTechnician(
        Long requestId, Long technicianId) {
            String email = SecurityContextHolder.getContext().getAuthentication().getName();
            
            ServiceRequest request = requestRepository.findById(requestId).orElseThrow(() -> new ServiceRequestNotFoundException("Request Not Found"));

            if(request.getBusiness() == null || !request.getBusiness().getEmail().equals(email)) {
                throw new ResponseStatusException(
                HttpStatus.FORBIDDEN,
                "This request does not belong to your business");
            }

             if (!"ACCEPTED".equals(request.getStatus())) {
                throw new ResponseStatusException(
                        HttpStatus.CONFLICT,
                        "Only accepted requests can be assigned");
            }

            Technician technician = technicianRepository.findById(technicianId)
                    .orElseThrow(() -> new ResponseStatusException(
                            HttpStatus.NOT_FOUND, "Technician not found"));

            if (!technician.getBusiness().getEmail().equals(email)) {
                throw new ResponseStatusException(
                        HttpStatus.FORBIDDEN,
                        "You can only assign your own technicians");
            }

            request.setTechnician(technician);
            request.setStatus("ASSIGNED");

            return convertToResponseDTO(requestRepository.save(request));
    
        }


    public ServiceRequestResponseDTO updateRequestStatus(Long id, String newStatus) {

        String email = SecurityContextHolder.getContext()
                .getAuthentication().getName();

        // Find the logged-in technician
        Technician technician = technicianRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Technician not found"));

        // Find the service request
        ServiceRequest request = requestRepository.findById(id)
                .orElseThrow(() -> new ServiceRequestNotFoundException( "Request not found"));

        // Ensure this request belongs to the logged-in technician
        if (request.getTechnician() == null ||
                !request.getTechnician().getId().equals(technician.getId())) {
            throw new ResponseStatusException(
                
                    HttpStatus.FORBIDDEN, "You are not assigned to this request");
        }

        // Validate the status progression
        if ("IN_PROGRESS".equals(newStatus)
                && "ASSIGNED".equals(request.getStatus())) {
            request.setStatus("IN_PROGRESS");

        } else if ("COMPLETED".equals(newStatus)
                && "IN_PROGRESS".equals(request.getStatus())) {
            request.setStatus("COMPLETED");

        } else {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Invalid status transition");
        }

        ServiceRequest updated = requestRepository.save(request);

        return convertToResponseDTO(updated);
    }

}