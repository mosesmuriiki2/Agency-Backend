package com.tl.spotcash.agencybanking.adapter.SOAP.Spotcash;


import com.fasterxml.jackson.databind.ObjectMapper;
import com.tl.spotcash.agencybanking.adapter.SOAP.Spotcash.stubs.MobileBanking;
import com.tl.spotcash.agencybanking.adapter.SOAP.Spotcash.stubs.MobileBankingPort;
import com.tl.spotcash.agencybanking.crudservice.CrudTransactionController;
import com.tl.spotcash.agencybanking.custommodels.CbsRequestData;
import com.tl.spotcash.agencybanking.custommodels.CbsResponseData;
import com.tl.spotcash.agencybanking.entity.SpXmlTemplates;
import com.tl.spotcash.agencybanking.utils.SharedFunctions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.env.Environment;

import javax.xml.ws.BindingProvider;
import javax.xml.ws.Holder;
import javax.xml.ws.soap.SOAPFaultException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.Authenticator;
import java.util.HashMap;
import java.util.Map;

public class MobileWebserviceStubsImpl {

	private static final Logger logger = LoggerFactory.getLogger(MobileWebserviceStubsImpl.class);

	private Environment environment;

	BigInteger clientId;

	CrudTransactionController crudTransactionController;

	SharedFunctions sharedFunctions = new SharedFunctions();

	Boolean useXmlTemplates = false;

	private String userName;
	private String password;
	private String host;
	private String cbsUrl;

	public MobileWebserviceStubsImpl(String userName, String password, String host, Environment environment) {
		this.userName = userName;
		this.password = password;
		this.host = host;
		this.environment = environment;
	}

	public MobileWebserviceStubsImpl(String userName, String password, String host, Environment environment,
                                     CrudTransactionController crudTransactionController, String cbsUrl,
                                     BigInteger clientId) {
		this.userName = userName;
		this.password = password;
		this.host = host;
		this.environment = environment;
		this.crudTransactionController = crudTransactionController;
		this.cbsUrl= cbsUrl;
		this.clientId = clientId;
	}

	public void authenticate_to_corebanking() {
		NtlmAuthenticator authenticator = new NtlmAuthenticator(userName, password);
		Authenticator.setDefault(authenticator);
	}

	/**
	 * @param requestData
	 * @return
	 * @throws Exception
	 */
	public CbsResponseData spotcash_cbs_call(CbsRequestData requestData) throws Exception {
		MobileBanking service = new MobileBanking();
		MobileBankingPort portType = service.getMobileBankingPort();
		CbsResponseData cbsresponse = new CbsResponseData();
		Holder<String> requestId = new Holder<>(requestData.getTransactionId());
		cbsresponse.setRequestId(requestId.value);
		Holder<String> phoneNo = new Holder<>(requestData.getMsisdn());
		Holder<Integer> transactionType = new Holder<>(Integer.parseInt(requestData.getServiceId()));
		Holder<String> amount = new Holder<>(requestData.getAmount());
		Holder<String> agentPhoneNo = new Holder<>(requestData.getAgent_msisdn());
		Holder<String> trnx_charges = new Holder<>(requestData.getTrnx_charges());
		Holder<String> accountNumber = new Holder<>(requestData.getAccount_number());// NPM...
		String customerType = requestData.getCustomerType();
		String description = " ";
		String fkeyString = "";
		if(requestData.getDescription() != null){
			if(!requestData.getDescription().equals(""))
				description = requestData.getDescription();
		}
		if(requestData.getUserId() != null){
			if(!requestData.getUserId().equals(""))
				fkeyString = requestData.getUserId();
		}
		/**
		 * These fields are not mandatory, but will hold return values, perfect
		 * example of mutable types in Java See
		 * <link>https://docs.oracle.com/javaee/7/api/javax/xml/ws/Holder.html</link>
		 */
		Holder<String> crAccount = new Holder<>("");
		Holder<String> status = new Holder<>("");
		Holder<String> fKey = new Holder<>(fkeyString);
		Holder<String> balance = new Holder<>("");
		Holder<String> message = new Holder<>("");
		Holder<String> response = new Holder<>("");
		Holder<String> responseMessage = new Holder<>("");
		Holder<String> startDate = new Holder<>("");
		Holder<String> endDate = new Holder<>("");
		Holder<String> startTime = new Holder<>("");
		Holder<String> endTime = new Holder<>("");
		Holder<String> emailaddress = new Holder<>("");

		BindingProvider bindingProvider = (BindingProvider) portType;
		bindingProvider.getRequestContext().put(
				BindingProvider.ENDPOINT_ADDRESS_PROPERTY,
				host);

		logger.info(requestId+" , "+ phoneNo+" , "+transactionType+" , "+amount+" , "+trnx_charges+" , "+accountNumber+" , "+crAccount+" , "+status+" , "+fKey+" , "+balance+" , "+message+" , "+response+" , "+responseMessage+" , "+ agentPhoneNo+" , "+customerType+" , "+description);
		logger.info("data to be posted to the cbs");
		logger.info(requestId.value+" , "+ phoneNo.value+" , "+transactionType.value+" , "+amount.value+" , "+trnx_charges.value+" , "+accountNumber.value+" , "+crAccount.value+" , "+status.value+" , "+fKey.value+" , "+balance.value+" , "+message.value+" , "+response.value+" , "+responseMessage.value+" , "+ agentPhoneNo.value+" , "+customerType+" , "+description);

		logger.info("Attempt for call to CBS for transaction "+requestId.value);
		//portType.spotcash(requestId, phoneNo, transactionType, amount, trnx_charges, accountNumber, crAccount, status, fKey, balance, message, response, responseMessage, agentPhoneNo, customerType,description);

		// Implementation to check for table locking.
		int count = 1;

		int retryCount = Integer.parseInt(environment.getRequiredProperty("datasource.spotcash.retryCbsTrxLockedTableCount"));
		long sleepTime = Long.parseLong(environment.getRequiredProperty("datasource.spotcash.retryCbsTrxLockedTableSleepTime"));
		while (count <= retryCount) {
			try {
				logger.info("Attempt number " + count + " for call to CBS for transaction "+requestId.value);
				useXmlTemplates = crudTransactionController.fetchclient_type(BigDecimal.valueOf(this.clientId.longValue())).getUseXmlTemplate().compareTo(BigInteger.ONE) == 0;
				if (useXmlTemplates) {
					ObjectMapper mapper = new ObjectMapper();
					Map<String, String> requestMap = mapper.convertValue(requestData, Map.class);
					SpXmlTemplates spXmlTemplates = crudTransactionController.fetchXmlTemplate("Spotcash", this.clientId);
					String request = sharedFunctions.xmlRequestFormatter(spXmlTemplates.getRequestXml(), new HashMap<String, String>(requestMap));
					logger.info("Request to CBS for Spotcash call "+request);
					String response1 = sharedFunctions.postToCbs("Spotcash", request, this.cbsUrl, this.userName, this.password);
					logger.info("Response from CBS for Spotcash call "+response1);
					responseMessage.value = sharedFunctions.responseFormatter(spXmlTemplates, response1, "responseMessage");
					response.value = sharedFunctions.responseFormatter(spXmlTemplates, response1, "responseCode");
				}
				else {
					portType.spotcash(requestId, phoneNo, transactionType, amount, trnx_charges, accountNumber, crAccount,
							status, fKey, balance, message, response, responseMessage, agentPhoneNo, customerType,
							description, startDate, endDate, startTime, endTime, emailaddress);
				}
				break;
			} catch (SOAPFaultException serverSOAPFaultException) {
				logger.info("Exception Message -- "  + serverSOAPFaultException.getMessage());
				if(serverSOAPFaultException.getMessage().contains("locked by another user")){
					logger.info("Count is at " + count);
					count++;
					Thread.sleep(sleepTime);
				} else {
					break;
				}
			}
		}

		cbsresponse.setBalance(balance.value);
		cbsresponse.setTransactionType(transactionType.value.toString());
		cbsresponse.setStatus(status.value);
		cbsresponse.setResponse(response.value);
		cbsresponse.setResponseMessage(responseMessage.value);
		cbsresponse.setAgentPhoneNo(agentPhoneNo.value);
		cbsresponse.setPhoneNo(phoneNo.value);
		cbsresponse.setAccountNumber(accountNumber.value);
		cbsresponse.setAmount(amount.value);
		return cbsresponse;
	}

}