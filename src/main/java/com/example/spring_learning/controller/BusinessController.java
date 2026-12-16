
package com.example.spring_learning.controller;

import com.example.spring_learning.dto.BusinessDTO;
import com.example.spring_learning.dto.BusinessResponseDTO;
import com.example.spring_learning.service.BusinessService;

import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;

@RestController
@RequestMapping("/businesses")
public class BusinessController {

    private final BusinessService businessService;

    public BusinessController(BusinessService businessService) {
        this.businessService = businessService;
    }

    @PostMapping
    public BusinessResponseDTO registerBusiness(@RequestBody BusinessDTO dto) {
        return businessService.registerBusiness(dto);
    }

    @GetMapping
    public Page<BusinessResponseDTO> getAllBusinesses(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(page, size);
        return businessService.getAllBusinesses(pageable);
    }

    @GetMapping("/{id}")
    public BusinessResponseDTO getBusinessById(@PathVariable Long id) {
        return businessService.getBusinessById(id);
    }

    @PutMapping("/{id}")
    public BusinessResponseDTO updateBusiness(
            @PathVariable Long id,
            @RequestBody BusinessDTO dto) {
        return businessService.updateBusiness(id, dto);
    }

    @PatchMapping("/{id}")
    public BusinessResponseDTO updatePartially(
            @PathVariable Long id,
            @RequestBody BusinessDTO dto) {
        return businessService.updatePartially(id, dto);
    }

    @DeleteMapping("/{id}")
    public String deleteBusiness(@PathVariable Long id) {
        return businessService.deleteBusiness(id);
    }

    @GetMapping("/search")
    public Page<BusinessResponseDTO> searchBusinesses(
            @RequestParam(defaultValue = "") String name,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(page, size);
        return businessService.searchBusinesses(name, pageable);
    }


    @GetMapping("/me")
    public BusinessResponseDTO getMyBusiness() {
        return businessService.getMyBusiness();
    }
}
