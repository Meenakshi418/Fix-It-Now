package com.example.spring_learning.service;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.spring_learning.dto.LoginRequest;
import com.example.spring_learning.dto.LoginResponse;
import com.example.spring_learning.repository.CustomerRepository;
import com.example.spring_learning.repository.TechnicianRepository;
import com.example.spring_learning.repository.BusinessRepository;
import com.example.spring_learning.security.JwtService;

@Service
public class AuthService {
    
    private final CustomerRepository customerRepository;
    private final TechnicianRepository technicianRepository;
    private final BusinessRepository businessRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(
            CustomerRepository customerRepository,
            TechnicianRepository technicianRepository,
            BusinessRepository businessRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService) {

        this.customerRepository = customerRepository;
        this.technicianRepository = technicianRepository;
        this.businessRepository = businessRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public LoginResponse login(LoginRequest request) {

        var customer = customerRepository.findByEmail(request.getEmail());

        if(customer.isPresent()) {
            var user = customer.get();

            if (passwordEncoder.matches(request.getPassword(), user.getPassword())) {
                String token = jwtService.generateToken(
                        user.getId(), user.getEmail(), "CUSTOMER");

                return new LoginResponse(
                        token, user.getEmail(), "CUSTOMER", user.getId());
            }
        throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED, "Invalid email or password");
        }

        var technician = technicianRepository.findByEmail(request.getEmail());

        if (technician.isPresent()) {
            var user = technician.get();

            if (passwordEncoder.matches(request.getPassword(), user.getPassword())) {
                String token = jwtService.generateToken(
                        user.getId(), user.getEmail(), "TECHNICIAN");

                return new LoginResponse(
                        token, user.getEmail(), "TECHNICIAN", user.getId());
            }

            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED, "Invalid email or password");
        }

        var business = businessRepository.findByEmail(request.getEmail());

        if (business.isPresent()) {
            var user = business.get();

            if (passwordEncoder.matches(request.getPassword(), user.getPassword())) {
                String token = jwtService.generateToken(
                        user.getId(), user.getEmail(), "BUSINESS");

                return new LoginResponse(
                        token, user.getEmail(), "BUSINESS", user.getId());
            }
        }

        throw new ResponseStatusException(
                HttpStatus.UNAUTHORIZED, "Invalid email or password");
    }
}
