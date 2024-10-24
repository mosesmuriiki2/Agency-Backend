package com.tl.spotcash.agencybanking.custommodels.event;

import lombok.Data;

@Data
public class RegisterMemberRequest {
    private String idNumber;
    private String eventId;
    private String clientId;
    private String storeUserId;
    private String authenticationMode;
    private String disbursementMethod;
    private String regComment;
}
