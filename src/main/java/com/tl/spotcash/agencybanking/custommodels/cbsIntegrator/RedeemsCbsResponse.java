package com.tl.spotcash.agencybanking.custommodels.cbsIntegrator;

import com.tl.spotcash.agencybanking.custommodels.event.RedeemItem;
import lombok.Data;

import java.util.List;

@Data
public class RedeemsCbsResponse {
    private List<RedeemItem> redeemedItems;

}
