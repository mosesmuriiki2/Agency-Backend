package com.tl.spotcash.agencybanking.custommodels;

import com.tl.spotcash.agencybanking.entity.*;

import java.util.List;

/**
 *
 * @author mwendwakelvin
 */
public class ConfigurationResponseMapper {

    SpAgents agent;
    SpAgentStores spAgentStores;
    List<SpAgentAuthentication> agentAuthenticationList;
    SpClients spClient;
    SpStoreUsers spAgentStoreUser;

    public SpAgents getAgent() {
        return agent;
    }

    public void setAgent(SpAgents agent) {
        this.agent = agent;
    }

    public SpAgentStores getAgentStores() {
        return spAgentStores;
    }

    public void setAgentStores(SpAgentStores spAgentStores) {
        this.spAgentStores = spAgentStores;
    }

    public List<SpAgentAuthentication> getAuthenticationList() {
        return agentAuthenticationList;
    }

    public void setAuthenticationList(List<SpAgentAuthentication> agentAuthenticationList) {
        this.agentAuthenticationList = agentAuthenticationList;
    }

    public SpClients getClient() {
        return spClient;
    }

    public void setClient(SpClients spClient) {
        this.spClient = spClient;
    }

    public SpStoreUsers getAgentStoreUsers() {
        return spAgentStoreUser;
    }

    public void setAgentStoreUsers(SpStoreUsers spAgentStoreUser) {
        this.spAgentStoreUser = spAgentStoreUser;
    }
}
