/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.tl.spotcash.agencybanking.custommodels;

/**
 *
 * @author clifford.owino
 */
public class ApiResponse {
    private String message;
    private String narration;

    private String successStatus; //00 -> success, 01 -> Fail

    public String getMassage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getNarration() {
        return narration;
    }

    public void setNarration(String narration) {
        this.narration = narration;
    }

    public String getSuccessStatus() {return successStatus;}

    public void setSuccessStatus(String successStatus) {this.successStatus = successStatus;}

    @Override
    public String toString() {
        return "ApiResponse{" + "massage=" + message + ", narration=" + narration + '}';
    }

}