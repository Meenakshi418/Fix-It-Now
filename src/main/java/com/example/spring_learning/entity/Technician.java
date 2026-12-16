package com.example.spring_learning.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "technicians")
public class Technician {

    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    @Column(unique = true)
    private String email;
    private String phone;
    private String skill;
    private String availability;
    @Column(name = "cost_per_service")
    private Double costPerService;
    @Column(nullable = false)
    private String password;
    @ManyToOne
    @JoinColumn(name = "business_id", nullable = false)
    private Business business;

    
    public String getPassword() {
        return password;
    }
    public Long getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public String getEmail() {
        return email;
    }
    public String getPhone() {
        return phone;
    }
    public String getSkill() {
        return skill;
    }
    public String getAvailability() {
        return availability;
    }
    public Double getCostPerService() {
        return costPerService;
    }
    public Business getBusiness() {
        return business;
    }

    
    public void setBusiness(Business business) {
        this.business = business;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public void setPhone(String phone) {
        this.phone = phone;
    }
    public void setSkill(String skill) {
        this.skill = skill;
    }
    public void setAvailability(String availability) {
        this.availability = availability;
    }
    public void setCostPerService(Double costPerService) {
        this.costPerService = costPerService;
    }
    public void setPassword(String password) {
        this.password = password;
    }

}
