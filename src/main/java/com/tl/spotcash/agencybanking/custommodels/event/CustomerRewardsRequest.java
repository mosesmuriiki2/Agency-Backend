package com.tl.spotcash.agencybanking.custommodels.event;

import lombok.Data;

import java.util.List;

@Data
public class CustomerRewardsRequest {
    private String clientId;
    private String eventId;
    private String customerId;
    List<RedeemItem> selectedItems;
    private String disbursementMethod;
    private String customerMsisdn;
    private String customerName;
}
