package com.tl.spotcash.agencybanking.custommodels;

public class ImsiAuthResponse {

    private String return_code;
    private String return_message;
    private String data;

    public ImsiAuthResponse() {
    }

    public ImsiAuthResponse(String return_code, String return_message, String data) {
        this.return_code = return_code;
        this.return_message = return_message;
        this.data = data;
    }

    public String getReturn_code() {
        return return_code;
    }

    public void setReturn_code(String return_code) {
        this.return_code = return_code;
    }

    public String getReturn_message() {
        return return_message;
    }

    public void setReturn_message(String return_message) {
        this.return_message = return_message;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    @Override
    public String toString() {
        return "ImsiAuthResponse{" +
                "return_code='" + return_code + '\'' +
                ", return_message='" + return_message + '\'' +
                ", data='" + data + '\'' +
                '}';
    }
}
