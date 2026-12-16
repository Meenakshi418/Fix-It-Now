
package com.example.spring_learning.service;

import com.example.spring_learning.dto.BusinessDTO;
import com.example.spring_learning.dto.BusinessResponseDTO;
import com.example.spring_learning.entity.Business;
import com.example.spring_learning.exception.DuplicateEmailException;
import com.example.spring_learning.repository.BusinessRepository;

import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.stream.Collectors;

@Service
public class BusinessService {

    private final BusinessRepository businessRepository;
    private final PasswordEncoder passwordEncoder;

    public BusinessService(BusinessRepository businessRepository,PasswordEncoder passwordEncoder) {
        this.businessRepository = businessRepository;
        this.passwordEncoder = passwordEncoder ;
    }


    public BusinessResponseDTO registerBusiness(BusinessDTO dto) {

        if (businessRepository.existsByEmail(dto.getEmail())) {
            throw new DuplicateEmailException("Email already registered");
        }

        Business business = new Business();
        business.setName(dto.getName());
        business.setPhone(dto.getPhone());
        business.setEmail(dto.getEmail());
        business.setAddress(dto.getAddress());
        business.setRating(0.0);
        business.setPassword(passwordEncoder.encode(dto.getPassword()));

        Business saved = businessRepository.save(business);

        return convertToResponseDTO(saved);
    }

    
    public Page<BusinessResponseDTO> getAllBusinesses(Pageable pageable) {
        return businessRepository.findAll(pageable)
                .map(this::convertToResponseDTO);
    }

    
    public BusinessResponseDTO getBusinessById(Long id) {
        Business business = getBusinessForCurrentUser(id);

        return convertToResponseDTO(business);
    }

    
    public BusinessResponseDTO updateBusiness(Long id, BusinessDTO dto) {

        Business business = getBusinessForCurrentUser(id);

        if (!business.getEmail().equals(dto.getEmail())
                && businessRepository.existsByEmail(dto.getEmail())) {
            throw new DuplicateEmailException("Email already registered");
        }

        business.setName(dto.getName());
        business.setPhone(dto.getPhone());
        business.setEmail(dto.getEmail());
        business.setAddress(dto.getAddress());

        Business updated = businessRepository.save(business);

        return convertToResponseDTO(updated);
    }

    
    public BusinessResponseDTO updatePartially(Long id, BusinessDTO dto) {

        Business business = getBusinessForCurrentUser(id);

        if (dto.getName() != null) {
            business.setName(dto.getName());
        }

        if (dto.getPhone() != null) {
            business.setPhone(dto.getPhone());
        }

        if (dto.getEmail() != null) {
            if (!business.getEmail().equals(dto.getEmail())
                    && businessRepository.existsByEmail(dto.getEmail())) {
                throw new DuplicateEmailException("Email already registered");
            }
            business.setEmail(dto.getEmail());
        }

        if (dto.getAddress() != null) {
            business.setAddress(dto.getAddress());
        }

        Business updated = businessRepository.save(business);

        return convertToResponseDTO(updated);
    }

    
    public String deleteBusiness(Long id) {

        Business business = getBusinessForCurrentUser(id);

        if (business.getServiceRequests() != null
                && !business.getServiceRequests().isEmpty()) {
            throw new RuntimeException(
                    "Cannot delete business because service requests are linked to it");
        }

        businessRepository.delete(business);

        return "Business deleted successfully with id: " + id;
    }

    
    public Page<BusinessResponseDTO> searchBusinesses(
            String name, Pageable pageable) {

        return businessRepository
                .findByNameContainingIgnoreCase(name, pageable)
                .map(this::convertToResponseDTO);
    }

    
    private BusinessResponseDTO convertToResponseDTO(Business business) {

        BusinessResponseDTO response = new BusinessResponseDTO();

        response.setId(business.getId());
        response.setName(business.getName());
        response.setPhone(business.getPhone());
        response.setEmail(business.getEmail());
        response.setAddress(business.getAddress());
        response.setRating(business.getRating());

        if (business.getServiceRequests() != null) {
            response.setServiceRequestIds(
                    business.getServiceRequests().stream()
                            .map(request -> request.getId())
                            .collect(Collectors.toList())
            );
        }

        return response;
    }


    private Business getBusinessForCurrentUser(Long id) {

        String email = SecurityContextHolder.getContext()
                .getAuthentication().getName();

        Business business = businessRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Business not found"));

        if (!business.getEmail().equals(email)) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "You cannot access another business profile");
        }

        return business;
    }


    public BusinessResponseDTO getMyBusiness() {

        String email = SecurityContextHolder.getContext()
                .getAuthentication().getName();

        Business business = businessRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Business not found"));

        return convertToResponseDTO(business);
    }
}
