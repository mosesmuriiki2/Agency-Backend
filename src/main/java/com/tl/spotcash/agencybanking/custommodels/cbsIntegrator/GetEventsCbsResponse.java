package com.tl.spotcash.agencybanking.custommodels.cbsIntegrator;

import lombok.Data;

@Data
public class GetEventsCbsResponse {
    private EventsCbsResponse responseMessage;
    private String responseCode;
    private String errorMessage;
}
