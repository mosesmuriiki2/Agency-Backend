package com.tl.spotcash.agencybanking.custommodels;

import com.fasterxml.jackson.annotation.JsonProperty;

public class EmployeeCheckinRequest {
    
    @JsonProperty("id")
    private String employeeId;
    
    // Getters and Setters
    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }
}