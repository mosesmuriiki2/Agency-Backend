package com.tl.spotcash.agencybanking.entity;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.sql.Timestamp;
import java.util.Objects;

@Entity
@Table(name = "SP_EMPLOYEES")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "SpEmployees.findAll", query = "SELECT s FROM SpEmployees s"),
    @NamedQuery(name = "SpEmployees.findById", query = "SELECT s FROM SpEmployees s WHERE s.id = :id"),
    @NamedQuery(name = "SpEmployees.findByEmployeeId", query = "SELECT s FROM SpEmployees s WHERE s.employeeId = :employeeId"),
    @NamedQuery(name = "SpEmployees.findByFirstName", query = "SELECT s FROM SpEmployees s WHERE s.firstName = :firstName"),
    @NamedQuery(name = "SpEmployees.findBySurname", query = "SELECT s FROM SpEmployees s WHERE s.surname = :surname"),
    @NamedQuery(name = "SpEmployees.findByEmail", query = "SELECT s FROM SpEmployees s WHERE s.email = :email"),
    @NamedQuery(name = "SpEmployees.findByPhoneNo", query = "SELECT s FROM SpEmployees s WHERE s.phoneNo = :phoneNo"),
    @NamedQuery(name = "SpEmployees.findByStatus", query = "SELECT s FROM SpEmployees s WHERE s.status = :status")})
public class SpEmployees implements Serializable {

    private static final long serialVersionUID = 1L;
    
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SP_EMPLOYEES_SEQ")
    @SequenceGenerator(name = "SP_EMPLOYEES_SEQ", sequenceName = "SP_EMPLOYEES_SEQ", allocationSize = 1)
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID")
    private BigDecimal id;
    
    @Column(name = "EMPLOYEE_ID")
    private String employeeId;
    
    @Column(name = "FIRST_NAME")
    private String firstName;
    
    @Column(name = "MIDDLE_NAME")
    private String middleName;
    
    @Column(name = "SURNAME")
    private String surname;
    
    @Column(name = "BRANCH_CODE")
    private String branchCode;
    
    @Column(name = "ID_NO")
    private String idNo;
    
    @Column(name = "PIN_NO")
    private String pinNo;
    
    @Column(name = "ADDRESS")
    private String address;
    
    @Column(name = "APPLICATION_NO")
    private String applicationNo;
    
    @Column(name = "GENDER")
    private String gender;
    
    @Column(name = "OCCUPATION")
    private String occupation;
    
    @Column(name = "PHONE_NO")
    private String phoneNo;
    
    @Column(name = "EMAIL")
    private String email;
    
    @Column(name = "DATE_OF_BIRTH")
    private Timestamp dateOfBirth;
    
    @Column(name = "PASSPORT_PHOTO")
    private String passportPhoto;
    
    @Column(name = "SIGNATURE")
    private String signature;
    
    @Column(name = "FRONT_ID")
    private String frontId;
    
    @Column(name = "BACK_ID")
    private String backId;
    
    @Column(name = "DEVICE_ID")
    private String deviceId;
    
    @Column(name = "AGENT_PHONE")
    private String agentPhone;
    
    @Column(name = "INTRODUCER")
    private String introducer;
    
    @Column(name = "MARITAL_STATUS")
    private String maritalStatus;
    
    @Column(name = "ID_ISSUE_DATE")
    private Timestamp idIssueDate;
    
    @Column(name = "MEM_REG_REQ_NEW_BIO_DATA")
    private String memRegReqNewBioData;
    
    @Column(name = "FINGERPRINT")
    private String fingerprint;
    
    @Column(name = "RESIDENCE")
    private String residence;
    
    @Column(name = "PAYROLL_NO")
    private String payrollNo;
    
    @Column(name = "AGENT_PHONE_NO")
    private String agentPhoneNo;
    
    @Column(name = "REGISTRATION_FORM")
    private String registrationForm;
    
    @Column(name = "STATUS")
    private String status;
    
    @Column(name = "DATE_CREATED")
    private Timestamp dateCreated;
    
    @Column(name = "DATE_MODIFIED")
    private Timestamp dateModified;
    
    @Column(name = "CLIENT_ID")
    private BigInteger clientId;
    
    @Column(name = "AGENT_ID")
    private BigInteger agentId;
    
    @Column(name = "AGENT_STORE_ID")
    private BigInteger agentStoreId;
    
    @Column(name = "CHECKIN_TIME")
    private Timestamp checkinTime;
    
    @Column(name = "CHECKIN_LOCATION")
    private String checkinLocation;

    public SpEmployees() {
    }

    public SpEmployees(BigDecimal id) {
        this.id = id;
    }

    // Getters and Setters
    public BigDecimal getId() {
        return id;
    }

    public void setId(BigDecimal id) {
        this.id = id;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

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

    public Timestamp getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(Timestamp dateOfBirth) {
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

    public String getFrontId() {
        return frontId;
    }

    public void setFrontId(String frontId) {
        this.frontId = frontId;
    }

    public String getBackId() {
        return backId;
    }

    public void setBackId(String backId) {
        this.backId = backId;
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

    public Timestamp getIdIssueDate() {
        return idIssueDate;
    }

    public void setIdIssueDate(Timestamp idIssueDate) {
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

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Timestamp getDateCreated() {
        return dateCreated;
    }

    public void setDateCreated(Timestamp dateCreated) {
        this.dateCreated = dateCreated;
    }

    public Timestamp getDateModified() {
        return dateModified;
    }

    public void setDateModified(Timestamp dateModified) {
        this.dateModified = dateModified;
    }

    public BigInteger getClientId() {
        return clientId;
    }

    public void setClientId(BigInteger clientId) {
        this.clientId = clientId;
    }

    public BigInteger getAgentId() {
        return agentId;
    }

    public void setAgentId(BigInteger agentId) {
        this.agentId = agentId;
    }

    public BigInteger getAgentStoreId() {
        return agentStoreId;
    }

    public void setAgentStoreId(BigInteger agentStoreId) {
        this.agentStoreId = agentStoreId;
    }

    public Timestamp getCheckinTime() {
        return checkinTime;
    }

    public void setCheckinTime(Timestamp checkinTime) {
        this.checkinTime = checkinTime;
    }

    public String getCheckinLocation() {
        return checkinLocation;
    }

    public void setCheckinLocation(String checkinLocation) {
        this.checkinLocation = checkinLocation;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof SpEmployees)) {
            return false;
        }
        SpEmployees other = (SpEmployees) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.tl.spotcash.agencybanking.entity.SpEmployees[ id=" + id + " ]";
    }
}