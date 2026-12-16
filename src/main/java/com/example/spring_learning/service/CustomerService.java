
package com.example.spring_learning.service;

import java.util.List;
import java.util.Objects;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.spring_learning.dto.CustomerDTO;
import com.example.spring_learning.dto.CustomerUpdateDTO;
import com.example.spring_learning.entity.Customer;
import com.example.spring_learning.exception.CustomerNotFoundException;
import com.example.spring_learning.exception.DuplicateEmailException;
import com.example.spring_learning.repository.CustomerRepository;
import org.springframework.security.core.context.SecurityContextHolder;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final PasswordEncoder passwordEncoder;

    public CustomerService(CustomerRepository customerRepository,
                           PasswordEncoder passwordEncoder) {
        this.customerRepository = customerRepository;
        this.passwordEncoder = passwordEncoder;
    }


    private CustomerDTO convertToDTO(Customer customer) {
        CustomerDTO dto = new CustomerDTO();
        dto.setName(customer.getName());
        dto.setEmail(customer.getEmail());
        dto.setPhone(customer.getPhone());
        dto.setAddress(customer.getAddress());
        return dto;
    }


    public CustomerDTO createCustomer(CustomerDTO customerDTO) {

        if (customerRepository.existsByEmail(customerDTO.getEmail())) {
            throw new DuplicateEmailException("Email already exists");
        }

        Customer customer = new Customer();
        customer.setName(customerDTO.getName());
        customer.setEmail(customerDTO.getEmail());
        customer.setPhone(customerDTO.getPhone());
        customer.setAddress(customerDTO.getAddress());

        customer.setPassword(passwordEncoder.encode(customerDTO.getPassword()));

        Customer savedCustomer = customerRepository.save(customer);

        return convertToDTO(savedCustomer);
    }


    public CustomerDTO updateCustomer(Long id, CustomerDTO customerDTO) {

        Authentication authentication =
            SecurityContextHolder.getContext().getAuthentication();

        String email = authentication.getName();

        Customer existingCustomer = customerRepository.findById(id)
                .orElseThrow(() -> new CustomerNotFoundException(
                        "Customer not found with id: " + id));

        if (!existingCustomer.getEmail().equals(email)) {
            throw new ResponseStatusException(
                HttpStatus.FORBIDDEN,
                "You cannot access another customer's profile"
            );
        }

        if (!Objects.equals(existingCustomer.getEmail(), customerDTO.getEmail())
                && customerRepository.existsByEmail(customerDTO.getEmail())) {
            throw new DuplicateEmailException("Email already exists");
        }

        existingCustomer.setName(customerDTO.getName());
        existingCustomer.setEmail(customerDTO.getEmail());
        existingCustomer.setPhone(customerDTO.getPhone());
        existingCustomer.setAddress(customerDTO.getAddress());

        Customer savedCustomer = customerRepository.save(existingCustomer);

        return convertToDTO(savedCustomer);
    }


    public CustomerDTO updateCustomerPartially(Long id, CustomerUpdateDTO dto) {

        Authentication authentication =
            SecurityContextHolder.getContext().getAuthentication();

        String email = authentication.getName();

        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new CustomerNotFoundException(
                        "Customer not found with id: " + id));

        if (!customer.getEmail().equals(email)) {
            throw new ResponseStatusException(
                HttpStatus.FORBIDDEN,
                "You cannot access another customer's profile"
            );
        }

        if (dto.getName() != null) {
            customer.setName(dto.getName());
        }
        if (dto.getEmail() != null) {
            if (!Objects.equals(customer.getEmail(), dto.getEmail())
                    && customerRepository.existsByEmail(dto.getEmail())) {
                throw new DuplicateEmailException("Email already exists");
            }
            customer.setEmail(dto.getEmail());
        }
        if (dto.getPhone() != null) {
            customer.setPhone(dto.getPhone());
        }
        if (dto.getAddress() != null) {
            customer.setAddress(dto.getAddress());
        }

        Customer savedCustomer = customerRepository.save(customer);

        return convertToDTO(savedCustomer);
    }


    public void deleteCustomer(Long id) {

        Authentication authentication =
            SecurityContextHolder.getContext().getAuthentication();

        String email = authentication.getName();

        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new CustomerNotFoundException(
                        "Customer not found with id: " + id));

        if (!customer.getEmail().equals(email)) {
            throw new ResponseStatusException(
                HttpStatus.FORBIDDEN,
                "You cannot access another customer's profile"
            );
        }

        customerRepository.delete(customer);
    }


    public Page<CustomerDTO> getAllCustomers(Pageable pageable) {
        return customerRepository.findAll(pageable)
                .map(this::convertToDTO);
    }


    public List<CustomerDTO> searchCustomersByName(String name) {
        return customerRepository.findByNameContainingIgnoreCase(name)
                .stream()
                .map(this::convertToDTO)
                .toList();
    }


    public Page<CustomerDTO> searchCustomers(String name, Pageable pageable) {
        return customerRepository
                .findByNameContainingIgnoreCase(name, pageable)
                .map(this::convertToDTO);
    }


    public CustomerDTO getMyProfile() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        String email = authentication.getName();

        Customer customer = customerRepository.findByEmail(email).orElseThrow(() -> new CustomerNotFoundException("Customer Not Found"));

        return convertToDTO(customer);
    }


    public CustomerDTO getCustomerByIdForCurrentUser(Long id) {

        Authentication authentication =
            SecurityContextHolder.getContext().getAuthentication();

        String email = authentication.getName();

        Customer customer = customerRepository.findById(id)
            .orElseThrow(() ->
                new CustomerNotFoundException("Customer not found"));

        if (!customer.getEmail().equals(email)) {
            throw new ResponseStatusException(
                HttpStatus.FORBIDDEN,
                "You cannot access another customer's profile"
            );
        }

        return convertToDTO(customer);
    }


    public List<CustomerDTO> getAllCustomersForCurrentUser() {

        Authentication authentication =
            SecurityContextHolder.getContext().getAuthentication();

        String email = authentication.getName();

        Customer customer = customerRepository.findByEmail(email)
            .orElseThrow(() ->
                new CustomerNotFoundException("Customer not found"));

        return List.of(convertToDTO(customer));
    }
}
