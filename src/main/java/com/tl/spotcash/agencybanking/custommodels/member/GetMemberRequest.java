package com.tl.spotcash.agencybanking.custommodels.member;

import lombok.Data;

@Data
public class GetMemberRequest {
    private String idNumber;
    private String clientId;
    private String eventId;
}
