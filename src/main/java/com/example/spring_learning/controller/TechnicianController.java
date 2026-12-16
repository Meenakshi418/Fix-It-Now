
package com.example.spring_learning.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;

import com.example.spring_learning.dto.TechnicianDTO;
import com.example.spring_learning.dto.TechnicianResponseDTO;
import com.example.spring_learning.service.TechnicianService;


@RestController
@RequestMapping("/technicians")
public class TechnicianController {

    private final TechnicianService technicianService;

    public TechnicianController(TechnicianService technicianService) {
        this.technicianService = technicianService;
    }



    @PostMapping
    public TechnicianResponseDTO registerTechnician(
            @RequestBody TechnicianDTO dto) {
        return technicianService.registerTechnician(dto);
    }


    @GetMapping("/all")
    public Page<TechnicianResponseDTO> getTechnicians(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(page, size);

        return technicianService.getAllTechnicians(pageable);
    }


    @GetMapping("/{id}")
    public TechnicianResponseDTO getTechnicianByID(
            @PathVariable Long id) {

        return technicianService.getTechnicianByID(id);
    }


    @PutMapping("/{id}")
    public TechnicianResponseDTO updateTechnicianDetails(@PathVariable Long id, @RequestBody TechnicianDTO dto) {
    
        return technicianService.updateTechnicianDetails(id,dto);
    }


    @PatchMapping("/{id}")
    public TechnicianResponseDTO updatePartiallyDetails(@PathVariable Long id, @RequestBody TechnicianDTO dto) {
    
        return technicianService.updatePartiallyDetails(id,dto);
    }


    @PatchMapping("/{id}/availability")
    public TechnicianResponseDTO changeAvailability(@PathVariable Long id, @RequestParam String availability) {
    
        return technicianService.changeAvailability(id,availability);
    }


    @DeleteMapping("/{id}")
    public String deleteTechnician(@PathVariable Long id) {
        return technicianService.deleteTechnician(id);
    }


    @GetMapping("/search")
    public Page<TechnicianResponseDTO> searchTechnician(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "") String skill,
            @RequestParam(defaultValue = "AVAILABLE") String availability
        ) {

        Pageable pageable = PageRequest.of(page, size);

        return technicianService.searchTechnician(skill, availability, pageable);
    }


    @GetMapping("/my")
    public Page<TechnicianResponseDTO> getMyTechnicians(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(page, size);

        return technicianService.getMyTechnicians(pageable);
    }
}
