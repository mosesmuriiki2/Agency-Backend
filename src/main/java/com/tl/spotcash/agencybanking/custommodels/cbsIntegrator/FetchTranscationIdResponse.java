package com.tl.spotcash.agencybanking.custommodels.cbsIntegrator;

import lombok.Data;

@Data
public class FetchTranscationIdResponse {
    String phoneNo;
    String trxId;
    String responseCode;
    String responseMessage;

}
