package com.tl.spotcash.agencybanking.pojo;

import java.util.List;
import java.util.Map;

public class AgentBalanceResponseMessage {
    private String agentid;

    public String getAgentid() {
        return agentid;
    }

    public void setAgentid(String agentid) {
        this.agentid = agentid;
    }

    public List<Map<String, Object>> getAccounts() {
        return accounts;
    }

    public void setAccounts(List<Map<String, Object>> accounts) {
        this.accounts = accounts;
    }

    public Map<String, Object> getMember() {
        return member;
    }

    public void setMember(Map<String, Object> member) {
        this.member = member;
    }

    private Map<String, Object> member;
    private List<Map<String, Object>> accounts;
}
