package com.example.spring_learning.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.spring_learning.exception.CustomerNotFoundException;
import com.example.spring_learning.service.CustomerService;
import com.example.spring_learning.dto.CustomerDTO;
import com.example.spring_learning.dto.CustomerUpdateDTO;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.validation.Valid;

@RestController
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    
    @GetMapping("/customers")
    public List<CustomerDTO> getAllCustomers() {
        return customerService.getAllCustomersForCurrentUser();
    }


    @GetMapping("/customers/{id}")
    public CustomerDTO getCustomerById(@PathVariable Long id) {
        return customerService.getCustomerByIdForCurrentUser(id);
    }


    @PostMapping("/customers")
    public CustomerDTO createCustomer(@Valid @RequestBody CustomerDTO customer) {
        return customerService.createCustomer(customer);
    }


    @ExceptionHandler(CustomerNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String handleCustomerNotFound(CustomerNotFoundException ex) {
        return ex.getMessage();
    }


    @PutMapping("/customers/{id}")
    public CustomerDTO updateCustomers(@PathVariable Long id, @Valid @RequestBody CustomerDTO customer) {
        return customerService.updateCustomer(id, customer);
    }


    @PatchMapping("/customers/{id}")
    public CustomerDTO updateCustomerPartially(@PathVariable Long id, @Valid @RequestBody CustomerUpdateDTO customer) {
        return customerService.updateCustomerPartially(id,customer);
    }


    @DeleteMapping("/customers/{id}")
    public String deleteCustomers(@PathVariable Long id){
        customerService.deleteCustomer(id);
        return "Succesfull deletion";
    }


    @GetMapping("/customers/page")
    public Page<CustomerDTO> getAllCustomers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "name") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {

        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        return customerService.getAllCustomers(pageable);
    }


    @GetMapping("/customers/search")
    public List<CustomerDTO> searchCustomers(@RequestParam String name) {
        return customerService.searchCustomersByName(name);
    }

    @GetMapping("/customers/search/page")
    public Page<CustomerDTO> searchCustomers(
            @RequestParam String name,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "name") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {

        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        return customerService.searchCustomers(name, pageable);
    }

    @GetMapping("/customers/me")
    public CustomerDTO getMyProfile() {
        return customerService.getMyProfile();
    }

}

