package com.example.spring_learning.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;

public class CustomerUpdateDTO {
    @Pattern(regexp = ".*\\S.*", message = "Name cannot be empty")
    private String name;

    @Email(message = "Provide a valid email address")
    private String email;

    @Pattern(regexp = "^[0-9]{10}$", message = "Phone number must be 10 digits")
    private String phone;

    @Pattern(regexp = ".*\\S.*", message = "Address cannot be empty")
    private String address;

    public CustomerUpdateDTO() {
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
