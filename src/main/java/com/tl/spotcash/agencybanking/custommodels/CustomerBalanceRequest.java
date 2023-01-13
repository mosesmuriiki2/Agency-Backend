package com.tl.spotcash.agencybanking.custommodels;


public class CustomerBalanceRequest {


    private String customerPhoneNumber;
    private Double amount;


    public CustomerBalanceRequest() {
    }

    public String getCustomerPhoneNumber() {
        return customerPhoneNumber;
    }

    public void setCustomerPhoneNumber(String customerPhoneNumber) {
        this.customerPhoneNumber = customerPhoneNumber;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }
}
