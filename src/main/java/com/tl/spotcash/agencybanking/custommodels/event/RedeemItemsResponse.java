package com.tl.spotcash.agencybanking.custommodels.event;

import lombok.Data;

import java.util.List;

@Data
public class RedeemItemsResponse {
    private String responseCode;
    private String errorMessage;
    private List<RedeemItem> redeemedItems;

}
