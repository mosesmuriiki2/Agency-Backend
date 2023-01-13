package com.tl.spotcash.agencybanking.service;

import com.tl.spotcash.agencybanking.custommodels.NewMember;
import com.tl.spotcash.agencybanking.custommodels.agent.AgentReportResponseMapper;
import com.tl.spotcash.agencybanking.custommodels.cbsIntegrator.*;
import com.tl.spotcash.agencybanking.entity.SpTransTempTable;

import java.util.HashMap;

/**
 *
 * @author clifford.owino
 */
public interface SpotcashCbsService {
    
    CbsAccountsResponseMapper fetchCustomerAccounts(String nationalId, String cbs_client_id);

    CbsTransactionsResponseMapper fetchTransactions(String cbs_client_id, String phoneNumber,
                                                    String startDate, String endDate,
                                                    String startTime, String endTime);

    NewMember insertNewMember(HashMap<String, String> requestMap);
    
    AgentReportResponseMapper fetchAgentReport(String deviceId, String phoneNo, String date_from, String date_to, String clientId);

    ValidateAccountResponseMapper validateCustomerAccounts(String accountNumber, String cbs_client_id);

    FetchImageResponseMapper fetchMemberImage(String idNumber, String cbs_client_id);

    CbsResponseMapper lockCustomerAccount(String accountNumber, String idNumber, String clientId);

    CbsNonMemberAccountsResponseMapper fetchNonMemberAccounts(String cbs_client_id);

    ReversalResponseMapper reverseTransaction(SpTransTempTable trx, SpTransTempTable originalTransaction);
}
