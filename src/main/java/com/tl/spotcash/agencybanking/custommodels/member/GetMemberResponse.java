package com.tl.spotcash.agencybanking.custommodels.member;

import lombok.Data;

@Data
public class GetMemberResponse {
    private String responseCode;
    private String errorMessage;
    private Member member;
}
