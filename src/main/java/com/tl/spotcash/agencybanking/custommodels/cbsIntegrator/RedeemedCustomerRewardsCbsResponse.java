package com.tl.spotcash.agencybanking.custommodels.cbsIntegrator;

import com.tl.spotcash.agencybanking.custommodels.event.RedeemedCustomerRewards;
import lombok.Data;

import java.util.List;

@Data
public class RedeemedCustomerRewardsCbsResponse {
    List<RedeemedCustomerRewards> redeemedCustomerRewards;
}
