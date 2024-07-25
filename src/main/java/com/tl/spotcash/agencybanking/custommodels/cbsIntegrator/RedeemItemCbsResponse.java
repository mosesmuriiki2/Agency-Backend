package com.tl.spotcash.agencybanking.custommodels.cbsIntegrator;

import lombok.Data;

@Data
public class RedeemItemCbsResponse {
    private RedeemsCbsResponse responseMessage;
    private String responseCode;
    private String errorMessage;
}
