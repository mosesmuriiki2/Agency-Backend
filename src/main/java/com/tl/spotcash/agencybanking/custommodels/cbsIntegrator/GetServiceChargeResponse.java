package com.tl.spotcash.agencybanking.custommodels.cbsIntegrator;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Data;

@Data

public class GetServiceChargeResponse {
    ServiceCharge serviceCharge;
    private String responseMessage;
    private String errorMessage;
    private String responseCode;

}
