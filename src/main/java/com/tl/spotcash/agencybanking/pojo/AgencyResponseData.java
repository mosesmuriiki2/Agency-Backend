package com.tl.spotcash.agencybanking.pojo;

public class AgencyResponseData {

    public AgentBalanceResponseMessage getResponseMessage() {
        return responseMessage;
    }

    public void setResponseMessage(AgentBalanceResponseMessage responseMessage) {
        this.responseMessage = responseMessage;
    }

    public String getAgentPhoneNo() {
        return agentPhoneNo;
    }

    public void setAgentPhoneNo(String agentPhoneNo) {
        this.agentPhoneNo = agentPhoneNo;
    }

    public String getReturnValue() {
        return returnValue;
    }

    public void setReturnValue(String returnValue) {
        this.returnValue = returnValue;
    }

    private AgentBalanceResponseMessage responseMessage;
    private String agentPhoneNo;
    private String returnValue;
}
