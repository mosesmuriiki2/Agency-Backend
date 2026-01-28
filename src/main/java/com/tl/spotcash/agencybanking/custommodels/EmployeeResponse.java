package com.tl.spotcash.agencybanking.custommodels;

import com.fasterxml.jackson.annotation.JsonProperty;

public class EmployeeResponse {
    
    @JsonProperty("id")
    private String id;
    
    @JsonProperty("name")
    private String name;
    
    @JsonProperty("position")
    private String position;
    
    @JsonProperty("department")
    private String department;
    
    @JsonProperty("email")
    private String email;
    
    @JsonProperty("phone")
    private String phone;
    
    @JsonProperty("fingerprint")
    private String fingerprint;
    
    @JsonProperty("status")
    private String status;
    
    // Constructors
    public EmployeeResponse() {}
    
    public EmployeeResponse(String id, String name, String position, String department, 
                          String email, String phone, String fingerprint, String status) {
        this.id = id;
        this.name = name;
        this.position = position;
        this.department = department;
        this.email = email;
        this.phone = phone;
        this.fingerprint = fingerprint;
        this.status = status;
    }
    
    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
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

    public String getFingerprint() {
        return fingerprint;
    }

    public void setFingerprint(String fingerprint) {
        this.fingerprint = fingerprint;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}