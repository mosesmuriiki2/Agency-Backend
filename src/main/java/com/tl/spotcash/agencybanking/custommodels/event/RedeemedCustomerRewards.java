package com.tl.spotcash.agencybanking.custommodels.event;

import lombok.Data;

@Data
public class RedeemedCustomerRewards {
    private String  id;
    private String redeemedItem;
    private String redeemedEvent;
    private String redeemedQuantity;
    private String redeemedDate;
    private String redeemedTime;
}
