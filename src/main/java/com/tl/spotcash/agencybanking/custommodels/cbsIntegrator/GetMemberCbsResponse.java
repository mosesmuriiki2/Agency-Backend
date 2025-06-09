package com.tl.spotcash.agencybanking.custommodels.cbsIntegrator;

import lombok.Data;

@Data
public class GetMemberCbsResponse {
    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    public String getResponseCode() {
        return responseCode;
    }

    public void setResponseCode(String responseCode) {
        this.responseCode = responseCode;
    }

    public MemberDetailsCbsResponse getResponseMessage() {
        return responseMessage;
    }

    public void setResponseMessage(MemberDetailsCbsResponse responseMessage) {
        this.responseMessage = responseMessage;
    }

    private MemberDetailsCbsResponse responseMessage;
    private String responseCode;
    private String errorMessage;

}
