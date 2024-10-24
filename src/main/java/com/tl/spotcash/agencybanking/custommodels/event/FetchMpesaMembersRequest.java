package com.tl.spotcash.agencybanking.custommodels.event;

import lombok.Data;

@Data
public class FetchMpesaMembersRequest {
    private String responseCode;
    private String responseMessage;
    private String newMembersPayload;
}
