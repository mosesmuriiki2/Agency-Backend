package com.tl.spotcash.agencybanking.custommodels.agent;

/**
 *
 * @author clifford.owino
 */
public class AgentReportResponseMapper {
    
    AgentReportResponse agentReportResponse;
    String errorMessage;
    String responseCode;

    public AgentReportResponse getAgentReportResponse() {
        return agentReportResponse;
    }

    public void setAgentReportResponse(AgentReportResponse agentReportResponse) {
        this.agentReportResponse = agentReportResponse;
    }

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
    
    
    
    
}
