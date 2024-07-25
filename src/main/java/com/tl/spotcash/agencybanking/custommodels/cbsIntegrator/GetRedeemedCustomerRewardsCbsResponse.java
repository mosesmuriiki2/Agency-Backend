package com.tl.spotcash.agencybanking.custommodels.cbsIntegrator;

import lombok.Data;

@Data
public class GetRedeemedCustomerRewardsCbsResponse {

    private RedeemedCustomerRewardsCbsResponse responseMessage;
    private String responseCode;
    private String errorMessage;
}
