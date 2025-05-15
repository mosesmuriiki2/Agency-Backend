package com.tl.spotcash.agencybanking.custommodels.cbsIntegrator;

import lombok.Data;

@Data
public class GetServiceChargeCbsResponse {
    private GetServiceChargeResponse responseMessage1;
    private String responseCode;
    private String errorMessage;
    private String errorString;
    private String responseMessage;
}
