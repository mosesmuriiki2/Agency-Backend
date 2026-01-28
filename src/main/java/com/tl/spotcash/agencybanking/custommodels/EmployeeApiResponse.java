package com.tl.spotcash.agencybanking.custommodels;

import com.fasterxml.jackson.annotation.JsonProperty;

public class EmployeeApiResponse {
    
    @JsonProperty("responseCode")
    private String responseCode;
    
    @JsonProperty("employee")
    private EmployeeResponse employee;
    
    @JsonProperty("message")
    private String message;
    
    @JsonProperty("errorMessage")
    private String errorMessage;
    
    @JsonProperty("successStatus")
    private String successStatus;
    
    @JsonProperty("registrationId")
    private String registrationId;
    
    @JsonProperty("narration")
    private String narration;
    
    @JsonProperty("cbsResponse")
    private String cbsResponse;
    
    @JsonProperty("checkinRecord")
    private CheckinRecordResponse checkinRecord;
    
    // Constructors
    public EmployeeApiResponse() {}
    
    public EmployeeApiResponse(String responseCode, String message) {
        this.responseCode = responseCode;
        this.message = message;
    }
    
    // Static factory methods for common responses
    public static EmployeeApiResponse success(String message) {
        EmployeeApiResponse response = new EmployeeApiResponse();
        response.setResponseCode("00");
        response.setMessage(message);
        return response;
    }
    
    public static EmployeeApiResponse error(String errorCode, String errorMessage) {
        EmployeeApiResponse response = new EmployeeApiResponse();
        response.setResponseCode(errorCode);
        response.setErrorMessage(errorMessage);
        response.setMessage(errorMessage);
        return response;
    }
    
    // Getters and Setters
    public String getResponseCode() {
        return responseCode;
    }

    public void setResponseCode(String responseCode) {
        this.responseCode = responseCode;
    }

    public EmployeeResponse getEmployee() {
        return employee;
    }

    public void setEmployee(EmployeeResponse employee) {
        this.employee = employee;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    public String getSuccessStatus() {
        return successStatus;
    }

    public void setSuccessStatus(String successStatus) {
        this.successStatus = successStatus;
    }

    public String getRegistrationId() {
        return registrationId;
    }

    public void setRegistrationId(String registrationId) {
        this.registrationId = registrationId;
    }

    public String getNarration() {
        return narration;
    }

    public void setNarration(String narration) {
        this.narration = narration;
    }

    public String getCbsResponse() {
        return cbsResponse;
    }

    public void setCbsResponse(String cbsResponse) {
        this.cbsResponse = cbsResponse;
    }

    public CheckinRecordResponse getCheckinRecord() {
        return checkinRecord;
    }

    public void setCheckinRecord(CheckinRecordResponse checkinRecord) {
        this.checkinRecord = checkinRecord;
    }
}