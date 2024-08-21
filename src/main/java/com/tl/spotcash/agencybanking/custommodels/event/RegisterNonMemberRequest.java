package com.tl.spotcash.agencybanking.custommodels.event;

import lombok.Data;

@Data
public class RegisterNonMemberRequest {
    private String fname;
    private String lname;
    private String sname;
    private String name;
    private String gender;
    private String storeUserId;
    private String clientId;
    private String eventId;
    private String idNumber;
    private String phone;
    private String email;
    private String authenticationMode;
}
