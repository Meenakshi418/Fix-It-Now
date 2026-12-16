package com.example.spring_learning.dto;

public class TechnicianDTO {

    private String name;
    private String email;
    private String phone;
    private String skill;
    private Double costPerService;
    private String password;

    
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
    public Double getCostPerService() {
        return costPerService;
    }
    public String getPassword() {
        return password;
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
    public void setCostPerService(Double costPerService) {
        this.costPerService = costPerService;
    }
    public void setPassword(String password) {
        this.password = password;
    }
    
}
