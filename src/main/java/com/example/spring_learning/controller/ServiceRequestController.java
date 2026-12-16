package com.example.spring_learning.controller;

import org.springframework.web.bind.annotation.RestController;

import com.example.spring_learning.dto.ServiceRequestDTO;
import com.example.spring_learning.dto.ServiceRequestResponseDTO;
import com.example.spring_learning.service.ServiceRequestService;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import java.util.List;

@RestController 
@RequestMapping("/service-requests")
public class ServiceRequestController {
    
    private final ServiceRequestService requestService;

    public ServiceRequestController(ServiceRequestService requestservice){
        this.requestService = requestservice;
    }

    @PostMapping
    public ServiceRequestResponseDTO createRequest(  @Valid @RequestBody ServiceRequestDTO dto) {
        return requestService.createRequest(dto);
    }


    @GetMapping
    public Page<ServiceRequestResponseDTO> getAllRequest(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "desc") String direction) {

        Sort sort = direction.equalsIgnoreCase("desc")
                   ? Sort.by(sortBy).descending()
                   : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page,size,sort);

        return requestService.getAllRequests(pageable);
    }


    @GetMapping("/status/{status}")
    public List<ServiceRequestResponseDTO> getRequestsByStatus(
            @PathVariable String status) {
        return requestService.getRequestsByStatus(status);
    }

    @GetMapping("/status/{status}/page")
    public Page<ServiceRequestResponseDTO> getRequestByPag(
            @PathVariable String status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {
        
        Pageable pageable = PageRequest.of(page, size);  

        return requestService.getRequestByPage(pageable, status);
    }
    
    
    @GetMapping("/{id}")
    public ServiceRequestResponseDTO getRequestById(@PathVariable Long id) {
        return requestService.getRequestById(id);
    }
    

    @GetMapping("/category/{category}")
    public Page<ServiceRequestResponseDTO> getRequestByCategor(
            @PathVariable String category,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {

        Pageable pageable = PageRequest.of(page, size);

        return requestService.getRequestByCategory(category, pageable);
    }


    @GetMapping("/my")
    public Page<ServiceRequestResponseDTO> getMyRequests(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(page, size);
        return requestService.getMyRequests(pageable);
    }


    @PatchMapping("/{id}/status")
    public ServiceRequestResponseDTO updateRequestStatus(
            @PathVariable Long id,
            @RequestParam String status) {

        return requestService.updateRequestStatus(id, status);
    }

    @GetMapping("/business/pending")
    public Page<ServiceRequestResponseDTO> getPendingRequests(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        return requestService.getPendingRequests(
                PageRequest.of(page, size));
    }


    @PatchMapping("/{id}/accept")
    public ServiceRequestResponseDTO acceptRequest(
            @PathVariable Long id) {

        return requestService.acceptRequest(id);
    }


    @PatchMapping("/{id}/assign/{technicianId}")
    public ServiceRequestResponseDTO assignTechnician(
            @PathVariable Long id,
            @PathVariable Long technicianId) {

        return requestService.assignTechnician(id, technicianId);
    }


   
}
