package com.tl.spotcash.agencybanking.custommodels;

import com.fasterxml.jackson.annotation.JsonProperty;

public class EmployeeRegistrationRequest {
    
    @JsonProperty("firstName")
    private String firstName;
    
    @JsonProperty("middleName")
    private String middleName;
    
    @JsonProperty("surname")
    private String surname;
    
    @JsonProperty("branchCode")
    private String branchCode;
    
    @JsonProperty("iDNo")
    private String idNo;
    
    @JsonProperty("pinNo")
    private String pinNo;
    
    @JsonProperty("address")
    private String address;
    
    @JsonProperty("applicationNo")
    private String applicationNo;
    
    @JsonProperty("gender")
    private String gender;
    
    @JsonProperty("occupation")
    private String occupation;
    
    @JsonProperty("phoneNo")
    private String phoneNo;
    
    @JsonProperty("email")
    private String email;
    
    @JsonProperty("dateOfBirth")
    private String dateOfBirth;
    
    @JsonProperty("passportPhoto")
    private String passportPhoto;
    
    @JsonProperty("signature")
    private String signature;
    
    @JsonProperty("frontID")
    private String frontID;
    
    @JsonProperty("backID")
    private String backID;
    
    @JsonProperty("deviceId")
    private String deviceId;
    
    @JsonProperty("agentPhone")
    private String agentPhone;
    
    @JsonProperty("introducer")
    private String introducer;
    
    @JsonProperty("maritalStatus")
    private String maritalStatus;
    
    @JsonProperty("iDIssueDate")
    private String idIssueDate;
    
    @JsonProperty("memRegReqNewBioData")
    private String memRegReqNewBioData;
    
    @JsonProperty("fingerprint")
    private String fingerprint;
    
    @JsonProperty("residence")
    private String residence;
    
    @JsonProperty("payrollNo")
    private String payrollNo;
    
    @JsonProperty("agentPhoneNo")
    private String agentPhoneNo;
    
    @JsonProperty("registrationForm")
    private String registrationForm;

    // Getters and Setters
    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getMiddleName() {
        return middleName;
    }

    public void setMiddleName(String middleName) {
        this.middleName = middleName;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getBranchCode() {
        return branchCode;
    }

    public void setBranchCode(String branchCode) {
        this.branchCode = branchCode;
    }

    public String getIdNo() {
        return idNo;
    }

    public void setIdNo(String idNo) {
        this.idNo = idNo;
    }

    public String getPinNo() {
        return pinNo;
    }

    public void setPinNo(String pinNo) {
        this.pinNo = pinNo;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getApplicationNo() {
        return applicationNo;
    }

    public void setApplicationNo(String applicationNo) {
        this.applicationNo = applicationNo;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getOccupation() {
        return occupation;
    }

    public void setOccupation(String occupation) {
        this.occupation = occupation;
    }

    public String getPhoneNo() {
        return phoneNo;
    }

    public void setPhoneNo(String phoneNo) {
        this.phoneNo = phoneNo;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(String dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getPassportPhoto() {
        return passportPhoto;
    }

    public void setPassportPhoto(String passportPhoto) {
        this.passportPhoto = passportPhoto;
    }

    public String getSignature() {
        return signature;
    }

    public void setSignature(String signature) {
        this.signature = signature;
    }

    public String getFrontID() {
        return frontID;
    }

    public void setFrontID(String frontID) {
        this.frontID = frontID;
    }

    public String getBackID() {
        return backID;
    }

    public void setBackID(String backID) {
        this.backID = backID;
    }

    public String getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(String deviceId) {
        this.deviceId = deviceId;
    }

    public String getAgentPhone() {
        return agentPhone;
    }

    public void setAgentPhone(String agentPhone) {
        this.agentPhone = agentPhone;
    }

    public String getIntroducer() {
        return introducer;
    }

    public void setIntroducer(String introducer) {
        this.introducer = introducer;
    }

    public String getMaritalStatus() {
        return maritalStatus;
    }

    public void setMaritalStatus(String maritalStatus) {
        this.maritalStatus = maritalStatus;
    }

    public String getIdIssueDate() {
        return idIssueDate;
    }

    public void setIdIssueDate(String idIssueDate) {
        this.idIssueDate = idIssueDate;
    }

    public String getMemRegReqNewBioData() {
        return memRegReqNewBioData;
    }

    public void setMemRegReqNewBioData(String memRegReqNewBioData) {
        this.memRegReqNewBioData = memRegReqNewBioData;
    }

    public String getFingerprint() {
        return fingerprint;
    }

    public void setFingerprint(String fingerprint) {
        this.fingerprint = fingerprint;
    }

    public String getResidence() {
        return residence;
    }

    public void setResidence(String residence) {
        this.residence = residence;
    }

    public String getPayrollNo() {
        return payrollNo;
    }

    public void setPayrollNo(String payrollNo) {
        this.payrollNo = payrollNo;
    }

    public String getAgentPhoneNo() {
        return agentPhoneNo;
    }

    public void setAgentPhoneNo(String agentPhoneNo) {
        this.agentPhoneNo = agentPhoneNo;
    }

    public String getRegistrationForm() {
        return registrationForm;
    }

    public void setRegistrationForm(String registrationForm) {
        this.registrationForm = registrationForm;
    }
}