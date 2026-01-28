package com.tl.spotcash.agencybanking.custommodels;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CheckinRecordResponse {
    
    @JsonProperty("id")
    private String id;
    
    @JsonProperty("employeeId")
    private String employeeId;
    
    @JsonProperty("checkinTime")
    private String checkinTime;
    
    @JsonProperty("location")
    private String location;
    
    @JsonProperty("status")
    private String status;
    
    // Constructors
    public CheckinRecordResponse() {}
    
    public CheckinRecordResponse(String id, String employeeId, String checkinTime, String location, String status) {
        this.id = id;
        this.employeeId = employeeId;
        this.checkinTime = checkinTime;
        this.location = location;
        this.status = status;
    }
    
    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public String getCheckinTime() {
        return checkinTime;
    }

    public void setCheckinTime(String checkinTime) {
        this.checkinTime = checkinTime;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}