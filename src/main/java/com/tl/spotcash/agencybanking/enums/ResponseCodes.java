package com.tl.spotcash.agencybanking.enums;

public enum ResponseCodes {
    SUCCESS("00"),
    FAILURE("01"),
    INCORRECT_PIN("02");

    private String code;

    ResponseCodes(String code){ this.code = code; }

    public String getCode() {return code;}
}
