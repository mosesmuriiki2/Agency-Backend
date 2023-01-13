package com.tl.spotcash.agencybanking.custommodels.cbsIntegrator;

/**
 *
 * @author AlexKiburu
 */
public class AgentIdAndBalanceResponseMapper {

    String balance;
    String agentId;
    String responseMessage;

    public String getBalance() {
        return balance;
    }

    public void setBalance(String balance) {
        this.balance = balance;
    }

    public String getAgentId() {
        return agentId;
    }

    public void setAgentId(String agentId) {
        this.agentId = agentId;
    }

    public String getResponseMessage() {
        return responseMessage;
    }

    public void setResponseMessage(String responseMessage) {
        this.responseMessage = responseMessage;
    }
}