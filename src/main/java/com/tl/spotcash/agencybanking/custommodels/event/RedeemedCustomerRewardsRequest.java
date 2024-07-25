package com.tl.spotcash.agencybanking.custommodels.event;

import lombok.Data;

@Data
public class RedeemedCustomerRewardsRequest {
    private String clientId;
    private String eventId;
    private String customerId;
}
