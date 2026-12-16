
package com.example.spring_learning.dto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class ServiceRequestDTO {

    @NotBlank(message = "Description is required")
    @Size(max = 255, message = "Description cannot exceed 255 characters")
    private String description;

    @NotBlank(message = "Category is required")
    @Size(max = 100, message = "Category cannot exceed 100 characters")
    private String category;

    @Size(max = 500, message = "Problem image URL cannot exceed 500 characters")
    private String problemImage;
    

    public String getDescription() {
        return description;
    }
    public String getCategory() {
        return category;
    }
    public String getProblemImage() {
        return problemImage;
    }


    public void setDescription(String description) {
        this.description = description;
    }
    public void setCategory(String category) {
        this.category = category;
    }
    public void setProblemImage(String problemImage) {
        this.problemImage = problemImage;
    }
}
