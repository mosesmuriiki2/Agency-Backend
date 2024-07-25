package com.tl.spotcash.agencybanking.custommodels.event;

import lombok.Data;

import java.util.List;

@Data
public class RedeemedCustomerRewardsResponse {
    private String responseCode;
    private String responseMessage;
    private String errorMessage;
    List<RedeemedCustomerRewards> redeemedCustomerRewards;
}
