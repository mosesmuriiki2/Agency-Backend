package com.tl.spotcash.agencybanking.custommodels;

import lombok.Data;

@Data
public class ValidateEventsResponse {
    private String responseCode;
    private String responseMessage;
    private String eventId;
}
