package com.example.spring_learning.dto;


public class BusinessDTO {
    private String name;
    private String phone;
    private String email;
    private String address;
    private Double rating;
    private String password;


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
    public String getPassword() {
        return password;
    }


    
    public void setPassword(String password) {
        this.password = password;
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
