package com.tl.spotcash.agencybanking.custommodels.cbsIntegrator;

import lombok.Data;

@Data
public class ServiceChargeRequest {
    private String customerPhoneNumber;
    private Double amount;
    private String transactionType;
    private String idNumber;
    private String clientId;
}
