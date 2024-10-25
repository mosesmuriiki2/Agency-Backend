package com.tl.spotcash.agencybanking.custommodels.event;

import lombok.Data;

@Data
public class RegisterNonMemberRequest {
    private String name;
    private String idNumber;
    private String phoneNumber;
    private String gender;
    private String storeUserId;
    private String clientId;
    private String eventId;
}
