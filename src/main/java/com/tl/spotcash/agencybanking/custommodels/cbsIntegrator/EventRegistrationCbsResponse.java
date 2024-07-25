package com.tl.spotcash.agencybanking.custommodels.cbsIntegrator;

import lombok.Data;

@Data
public class EventRegistrationCbsResponse {
    private String eventId;
    private String responseCode;
    private String responseMessage;
}
