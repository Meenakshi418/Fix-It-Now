package com.example.spring_learning.entity;


import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "businesses")
public class Business {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String phone;
    @Column(unique=true)
    private String email;
    private String address;
    private Double rating;
    @Column(nullable = false)
    private String password;
    @OneToMany(mappedBy = "business")
    private List<ServiceRequest> serviceRequests = new ArrayList<>();
    @OneToMany(mappedBy = "business")
    private List<Technician> technicians = new ArrayList<>();


    public Long getId() {
        return id;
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
    public List<ServiceRequest> getServiceRequests() {
        return serviceRequests;
    }
    public String getPassword() {
        return password;
    }
    public List<Technician> getTechnicians() {
        return technicians;
    }

    
    public void setTechnicians(List<Technician> technicians) {
        this.technicians = technicians;
    }
    public void setPassword(String password) {
        this.password = password;
    }
    public void setId(Long id) {
        this.id = id;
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
    public void setServiceRequests(List<ServiceRequest> serviceRequests) {
        this.serviceRequests = serviceRequests;
    }
}
