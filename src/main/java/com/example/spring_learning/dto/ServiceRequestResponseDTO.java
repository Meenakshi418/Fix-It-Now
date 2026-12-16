package com.example.spring_learning.dto;

import java.time.LocalDateTime;

public class ServiceRequestResponseDTO {

    private Long id;
    private String description;
    private String category;
    private String status;
    private LocalDateTime createdAt;
    private String problemImage;
    private Long customerId;
    private Long businessId;
    private Long technicianId;

    
    public Long getId() {
        return id;
    }
    public String getDescription() {
        return description;
    }
    public String getCategory() {
        return category;
    }
    public String getStatus() {
        return status;
    }
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    public String getProblemImage() {
        return problemImage;
    }
    public Long getCustomerId() {
        return customerId;
    }
    public Long getBusinessId() {
        return businessId;
    }
    public Long getTechnicianId() {
        return technicianId;
    }


    
    public void setId(Long id) {
        this.id = id;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public void setCategory(String category) {
        this.category = category;
    }
    public void setStatus(String status) {
        this.status = status;
    }
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    public void setProblemImage(String problemImage) {
        this.problemImage = problemImage;
    }
    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }
    public void setBusinessId(Long businessId) {
        this.businessId = businessId;
    }
    public void setTechnicianId(Long technicianId) {
        this.technicianId = technicianId;
    }


    

}