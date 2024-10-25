package com.tl.spotcash.agencybanking.custommodels.event;

import lombok.Data;

@Data
public class RegisterNonMemberResponse {
    private String responseCode;
    private String responseMessage;
    private String errorMessage;
}
