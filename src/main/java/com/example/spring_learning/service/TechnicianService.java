package com.example.spring_learning.service;

import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.example.spring_learning.dto.TechnicianDTO;
import com.example.spring_learning.dto.TechnicianResponseDTO;
import com.example.spring_learning.entity.Technician;
import com.example.spring_learning.exception.DuplicateEmailException;
import com.example.spring_learning.repository.TechnicianRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import com.example.spring_learning.entity.Business;
import com.example.spring_learning.repository.BusinessRepository;
import org.springframework.security.core.context.SecurityContextHolder;

@Service
public class TechnicianService {

    private final TechnicianRepository technicianRepository;
    private final PasswordEncoder passwordEncoder;
    private final BusinessRepository businessRepository;

    public TechnicianService(TechnicianRepository technicianRepository, PasswordEncoder passwordEncoder, BusinessRepository businessRepository){
        this.technicianRepository = technicianRepository;
        this.passwordEncoder = passwordEncoder;
        this.businessRepository = businessRepository;
    }


    public TechnicianResponseDTO registerTechnician(TechnicianDTO dto){
        // Identify the logged-in business
        String email = SecurityContextHolder.getContext()
                .getAuthentication().getName();

        Business business = businessRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Business not found"));

        Technician technician = new Technician();

        technician.setName(dto.getName());
        technician.setEmail(dto.getEmail());
        technician.setPhone(dto.getPhone());
        technician.setSkill(dto.getSkill());
        technician.setCostPerService(dto.getCostPerService());

        technician.setPassword(
                passwordEncoder.encode(dto.getPassword())
        );

        technician.setAvailability("AVAILABLE");

        // Associate technician with the logged-in business
        technician.setBusiness(business);

        Technician saved = technicianRepository.save(technician);

        return convertToResponseDTO(saved);
    
    }


    public Page<TechnicianResponseDTO> getAllTechnicians(Pageable pageable){
        return technicianRepository.findAll(pageable)
        .map(this::convertToResponseDTO);
    }


    public TechnicianResponseDTO getTechnicianByID(Long id){
        Technician technician = getTechnicianForCurrentUser(id);

        return convertToResponseDTO(technician);
    }


    public TechnicianResponseDTO convertToResponseDTO(Technician technician){
        TechnicianResponseDTO response = new TechnicianResponseDTO();

        response.setId(technician.getId());
        response.setName(technician.getName());
        response.setEmail(technician.getEmail());
        response.setPhone(technician.getPhone());
        response.setSkill(technician.getSkill());
        response.setAvailability(technician.getAvailability());
        response.setCostPerService(technician.getCostPerService());

        return response;
    }


    public TechnicianResponseDTO updateTechnicianDetails(Long id, TechnicianDTO dto) {
        Technician technician = getTechnicianForCurrentUser(id);

        if (!technician.getEmail().equals(dto.getEmail())
                && technicianRepository.existsByEmail(dto.getEmail())) {
            throw new DuplicateEmailException("Email is already registered");
        }

        technician.setName(dto.getName());
        technician.setEmail(dto.getEmail());
        technician.setPhone(dto.getPhone());
        technician.setSkill(dto.getSkill());
        technician.setCostPerService(dto.getCostPerService());

        if (dto.getPassword() != null && !dto.getPassword().isBlank()) {
            technician.setPassword(passwordEncoder.encode(dto.getPassword()));
        }

        Technician updated = technicianRepository.save(technician);
        return convertToResponseDTO(updated);
    }


    public TechnicianResponseDTO updatePartiallyDetails(Long id, TechnicianDTO dto){
        Technician technician = getTechnicianForCurrentUser(id);

        if (dto.getName() != null){
            technician.setName(dto.getName());
        }
        if (dto.getPhone() != null){
            technician.setPhone(dto.getPhone());
        }
        if (dto.getEmail() != null){
            if (!technician.getEmail().equals(dto.getEmail())
                && technicianRepository.existsByEmail(dto.getEmail())) {
                throw new DuplicateEmailException("Email is already registered");
            }
            technician.setEmail(dto.getEmail());
        }
        if (dto.getSkill() != null){
            technician.setSkill(dto.getSkill());
        }
        if (dto.getCostPerService() != null){
            technician.setCostPerService(dto.getCostPerService());
        }
        if (dto.getPassword() != null && !dto.getPassword().isBlank()) {
            technician.setPassword(passwordEncoder.encode(dto.getPassword()));
        }

        Technician updated = technicianRepository.save(technician);
        return convertToResponseDTO(updated);
    }


    public TechnicianResponseDTO changeAvailability(Long id, String availability){

        Technician technician = getTechnicianForCurrentUser(id);

        if (!"AVAILABLE".equals(availability)
                && !"UNAVAILABLE".equals(availability)) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Invalid availability status"
            );
        }

        technician.setAvailability(availability);

        Technician updated = technicianRepository.save(technician);
        return convertToResponseDTO(updated);
    }


    public String deleteTechnician(Long id){
        Technician technician = getTechnicianForCurrentUser(id);

        technicianRepository.delete(technician);

        return "Technician deleted Succesfully with id: " + id;

    }


    public Page<TechnicianResponseDTO> searchTechnician(String skill, String availability,Pageable pageable){
        return technicianRepository.findBySkillContainingIgnoreCaseAndAvailability(skill, availability, pageable)
        .map(this::convertToResponseDTO);
    }


    private Technician getTechnicianForCurrentUser(Long id) {

        String email = SecurityContextHolder.getContext()
                .getAuthentication().getName();

        Technician technician = technicianRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Technician not found"
                ));

        if (!technician.getEmail().equals(email)) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "You cannot access another technician's profile"
            );
        }

        return technician;
    }


    public Page<TechnicianResponseDTO> getMyTechnicians(Pageable pageable){
        String email =  SecurityContextHolder.getContext().getAuthentication().getName();

        return technicianRepository.findByBusiness_Email(email, pageable).map(this::convertToResponseDTO);
    }
}
