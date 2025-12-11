package com.tl.spotcash.agencybanking.custommodels.member;

import lombok.Data;

import java.util.List;

@Data
public class Member {
    private String name;
    private String memberNumber;
    private String idNumber;
    private String image;
    private String eventRegistrationStatus;
    private List<String> fingerprints;
    private String phoneNumber;
    private String shareBalance;
    private String nwdBalance;
    private String redeemStatus;
    private String timeRegistered;
    private String authenticationMode;
    private String message;
    private List<Signatory> signatories;

}
