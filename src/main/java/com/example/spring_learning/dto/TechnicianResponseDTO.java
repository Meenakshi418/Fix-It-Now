package com.example.spring_learning.dto;

public class TechnicianResponseDTO {
    
    private Long id;
    private String name;
    private String email;
    private String phone;
    private String skill;
    private String availability;
    private Double costPerService;

    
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

    
}
