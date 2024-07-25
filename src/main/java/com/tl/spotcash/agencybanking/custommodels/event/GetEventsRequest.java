package com.tl.spotcash.agencybanking.custommodels.event;

import lombok.Data;

@Data
public class GetEventsRequest {
    private String storeUserId;
    private String clientId;
}
