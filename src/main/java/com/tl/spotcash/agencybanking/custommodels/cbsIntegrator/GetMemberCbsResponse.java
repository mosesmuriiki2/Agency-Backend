package com.tl.spotcash.agencybanking.custommodels.cbsIntegrator;

import lombok.Data;

@Data
public class GetMemberCbsResponse {

    private MemberDetailsCbsResponse responseMessage;
    private String responseCode;
    private String errorMessage;

}
