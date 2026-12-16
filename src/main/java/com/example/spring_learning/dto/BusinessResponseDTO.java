package com.example.spring_learning.dto;

import java.util.ArrayList;

import java.util.List;

public class BusinessResponseDTO {
    private Long id;
    private String name;
    private String phone;
    private String email;
    private String address;
    private Double rating;
    private List<Long> serviceRequestIds = new ArrayList<>();


    public Long getId() {
        return id;
    }
    public List<Long> getServiceRequestIds() {
        return serviceRequestIds;
    }
    public String getName() {
        return name;
    }
    public String getPhone() {
        return phone;
    }
    public String getEmail() {
        return email;
    }
    public String getAddress() {
        return address;
    }
    public Double getRating() {
        return rating;
    }


    public void setId(Long id) {
        this.id = id;
    }
    public void setServiceRequestIds(List<Long> serviceRequestIds) {
        this.serviceRequestIds = serviceRequestIds;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setPhone(String phone) {
        this.phone = phone;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public void setAddress(String address) {
        this.address = address;
    }
    public void setRating(Double rating) {
        this.rating = rating;
    }


}
