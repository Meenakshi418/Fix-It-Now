package com.example.spring_learning.dto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class CustomerDTO {
    @NotBlank(message = "Name cannt be empty.")
    private String name;
    @NotBlank
    @Email(message = "Provide a valide email address")
    private String email;
    @NotBlank(message = "Phone number cannt be empty.")
    @Pattern(
        regexp = "^[0-9]{10}$", 
        message = "Phone number must be 10 digits"
    )
    private String phone;
    @NotBlank(message = "Address cannt be empty.")
    private String address;
    @Column(nullable = false)
    private String password;

    
    public CustomerDTO() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }
    
    public void setPassword(String password) {
        this.password = password;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}