package com.tl.spotcash.agencybanking.service;

import com.tl.spotcash.agencybanking.controller.api.ApiRequestController;
import com.tl.spotcash.agencybanking.crudservice.CrudTransactionController;
import com.tl.spotcash.agencybanking.custommodels.cbsIntegrator.*;
import com.tl.spotcash.agencybanking.custommodels.event.FetchMpesaMembersRequest;
import com.tl.spotcash.agencybanking.entity.SpPostCompletedTransactionsCbs;
import com.tl.spotcash.agencybanking.entity.SpTransTempTable;
import com.tl.spotcash.agencybanking.xiputils.SpotcashTrxDetails;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.List;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class FetchMpesaMembersScheduleTask {
    private final ApiRequestController apiRequestController;
    @Autowired
    SpotcashCbsService cbsService;

    @Autowired
    CrudTransactionController crudTransactionController;
    private String validationResponseMessage;

    @Scheduled(initialDelay = 5000, fixedDelay = 5000)
    public void fetchMpesaMembers() throws IOException {
        //LOGGER.info("Initiating Fail Pending transaction");
        FetchMpesaMembersRequest request = new FetchMpesaMembersRequest();
        request.setResponseCode("");
        request.setResponseMessage("");
        request.setNewMembersPayload("");
        String clientId = "52";
        String serviceId = "798";

        // Fetch the response from the service
        FetchMemberByMpesaCbsResponse fetchMemberByMpesaCbsResponse = cbsService.fetchMemberByMpesaCbsResponse(request, clientId);

        // Check if the response is valid and has the right code
        if (fetchMemberByMpesaCbsResponse != null && "00".equalsIgnoreCase(fetchMemberByMpesaCbsResponse.getResponseCode())) {

            // Get the new members payload
            NewMembersPayload newMembersPayload = fetchMemberByMpesaCbsResponse.getNewMembersPayload();

            // Check if the payload contains any members
            if (newMembersPayload != null && newMembersPayload.getNewMembersMpesa() != null) {

                // Iterate through each member in the payload
                for (NewMembersMpesa newMember : newMembersPayload.getNewMembersMpesa()) {

                    String customerMsisdn = newMember.getPhoneNo();
                    //String amount = newMember.getAmount();
                    BigDecimal amountConverted = null;
                    String amount = newMember.getAmount();
                    if (amount != null && !amount.trim().isEmpty()) {
                        // Remove any commas from the amount string before converting
                        amount = amount.replace(",", "");
                         amountConverted = new BigDecimal(amount);
                    } else {
                        // Handle the null or empty amount case
                        throw new IllegalArgumentException("Amount is null or empty");
                    }

                    validationResponseMessage = apiRequestController.validateFloat(amountConverted, new BigDecimal(clientId), customerMsisdn, crudTransactionController, serviceId);
                    if (validationResponseMessage.contains("00")) {


                        // Create a new transaction object for each member
                        SpotcashTrxDetails transactionDataObj = new SpotcashTrxDetails();

                        // Set the transaction details using the member data
                        transactionDataObj.setAmount(newMember.getAmount());  // Set the amount
                        transactionDataObj.setCustomer_msisdn(newMember.getPhoneNo());  // Use phone number from member
                        transactionDataObj.setCustomer_name(newMember.getMemberName());  // Set customer name or other relevant field
                        transactionDataObj.setAgentPhoneNumber(newMember.getAgentDevicePhoneNo());
                        transactionDataObj.setClient_id(clientId);  // Set the client ID
                        //transactionDataObj.setSpotcash_agent_id(new BigInteger(agentId));  // Set the agent ID
                        transactionDataObj.setSpotcash_service_id(serviceId);  // Set the service ID

                        String trxId = apiRequestController.createTransTempPayment(transactionDataObj, null,null,null);
                        log.info("transaction ID {}", trxId);
                        SpTransTempTable spTransTempTable = crudTransactionController.getTransaction(trxId);
                        spTransTempTable.setTrxStatus(BigInteger.valueOf(2));
                        spTransTempTable.setIntermediateStatus(BigInteger.valueOf(1));
                        spTransTempTable.setRespCode("00");
                        spTransTempTable.setNotifyCbs(0);
                        //spTransTempTable.setTrxStatus(BigInteger.valueOf(4));
                        spTransTempTable.setCbsDocNo(newMember.getDocumentNo());
                        crudTransactionController.updateTransTempTable(spTransTempTable);

                        // Now process or save the transaction object as needed
                        // e.g., transactionService.saveTransaction(transactionDataObj);
                    }

                }
            }
        }

    }

   //@Scheduled(initialDelay = 5000, fixedDelay = 5000)
    public void isPosted() throws IOException{
        //fetch the completed mpesa
        Optional<List<SpPostCompletedTransactionsCbs>> spPostCompletedTransactionsCbs = crudTransactionController.fetchSpPostCompleteTransactionsCbs();
        if (spPostCompletedTransactionsCbs != null && spPostCompletedTransactionsCbs.isPresent()){
            for (SpPostCompletedTransactionsCbs spPostCompletedTransactionsCbs1 : spPostCompletedTransactionsCbs.get()) {
                FetchTranscationIdRequest request = new FetchTranscationIdRequest();
                String clientId = "52";
                request.setPhoneNo(spPostCompletedTransactionsCbs1.getMsisdn());
                request.setTrxId(spPostCompletedTransactionsCbs1.getTrxId());
                FetchTranscationIdResponse fetchTranscationIdResponse = cbsService.fetchTranscationIdResponse(request, clientId);
                //if response is available
                if (fetchTranscationIdResponse != null && fetchTranscationIdResponse.getResponseCode().equalsIgnoreCase("00")){
                    log.info("posted to cbs successfully");
                    SpTransTempTable spTransTempTable = crudTransactionController.getTransaction(spPostCompletedTransactionsCbs1.getTrxId());
                    spTransTempTable.setNotifyCbs(1);
                    crudTransactionController.updateTransTempTable(spTransTempTable);


                }

            }
        }


    }

}
