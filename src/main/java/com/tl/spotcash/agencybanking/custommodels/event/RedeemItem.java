package com.tl.spotcash.agencybanking.custommodels.event;

import lombok.Data;

@Data
public class RedeemItem {
    private String rewardName;
    private Double quantity;
    private String itemStatus;
    private String maxRewardCount;
    private String cashDisbursementMethod; //CASH, FOSA, MPESA
}
