package com.tl.spotcash.agencybanking.custommodels.cbsIntegrator;

import lombok.Data;

@Data
public class FetchTranscationIdRequest {
    String phoneNo;
    String trxId;
    String paymentReference;
    String eventId;
    String responseCode;
    String responseMessage;
}
