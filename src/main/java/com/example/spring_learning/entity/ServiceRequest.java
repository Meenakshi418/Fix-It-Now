
package com.example.spring_learning.entity;


import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "service_requests")
public class ServiceRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String description;

    private String category;

    private String status;

    private LocalDateTime createdAt;

    private String problemImage;

    @ManyToOne
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    @ManyToOne
    @JoinColumn(name = "business_id")
    private Business business;

    @ManyToOne
    @JoinColumn(name = "technician_id")
    private Technician technician;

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
    public Customer getCustomer() {
        return customer;
    }
    public Business getBusiness() {
        return business;
    }
    public  Technician getTechnician() {
        return technician;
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
    public void setCustomer(Customer customer) {
        this.customer = customer;
    }
    public void setBusiness(Business business) {
        this.business = business;
    }
    public void setTechnician(Technician technician) {
        this.technician = technician;
    }
}
