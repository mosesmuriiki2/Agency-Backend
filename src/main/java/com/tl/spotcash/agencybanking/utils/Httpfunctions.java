
package com.tl.spotcash.agencybanking.utils;

import com.tl.spotcash.agencybanking.custommodels.ApiRespons;
import com.tl.spotcash.agencybanking.custommodels.CbsRequestData;
import com.tl.spotcash.agencybanking.custommodels.CbsResponseData;
import org.json.JSONException;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import java.net.URI;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;

/**
 *
 * @author moha
 */
public class Httpfunctions {
    private static final Logger LOGGER = LoggerFactory.getLogger(Httpfunctions.class);

    public static JSONObject makePaymentToPdsl(Environment env, CbsRequestData cbsrequestdata, CbsResponseData cbsResponse) {
        LOGGER.info("REQUEST TO MAKE PAYMENTS TO PDSL FOR ID " + cbsrequestdata.getTransactionId() + " SERVICE ID AS " + cbsrequestdata.getServiceId());
        Map<String, String> payload = new HashMap<>();
        String pdsl_uri = null;
        try {
            if (cbsrequestdata.getServiceId().equalsIgnoreCase("71")) {
                pdsl_uri = env.getProperty("datasource.spotcash.kplcPostpaidUrl");
            } else {
                pdsl_uri = env.getRequiredProperty("datasource.spotcash.kplcTokensUrl");
            }
            URI uri = new URI(pdsl_uri);
            // Model request to send to pdsl
            payload.put("amount", cbsrequestdata.getAmount());
            payload.put("meterNumber", cbsrequestdata.getDescription());
            RestTemplate restTemplate = new RestTemplate();
            HttpHeaders headers = new HttpHeaders();
            headers.set("WatchDog", env.getRequiredProperty("datasource.spotcash.pdslAuthToken"));
            LOGGER.info("PDSL URL >><< " + uri);

            HttpEntity<Map<String, String>> entity = new HttpEntity<>(payload, headers);

            ResponseEntity<String> result = restTemplate.postForEntity(uri, entity, String.class);

            LOGGER.info("Response status pdsl {} " + result.getStatusCode());
            LOGGER.info("Response body pdsl {} " + result.getBody());
            JSONObject pdslj1 = new JSONObject(result.getBody());
            LOGGER.info("pdslj1 "+pdslj1);

            return pdslj1;
        }  catch(Exception e){
            e.printStackTrace();
            LOGGER.info("PDSL PAYMENT ERROR OCCURRED " + e.getLocalizedMessage());
            return null;
        }
    }

    public static ApiRespons processPdslResponse(JSONObject pdslResponse){
        ApiRespons apiResponse = new ApiRespons();
        apiResponse.setResponseCode("01");
        // check for nullity of response
        if(pdslResponse == null){
            apiResponse.setMessage("Your request could not be completed");
            apiResponse.setResponseBody(null);
        } else{
            try {
                if(pdslResponse.getString("responseCode").equalsIgnoreCase("01")){ // unsuccessfull call
                    apiResponse.setMessage(pdslResponse.getString("responseDescription"));
                    apiResponse.setResponseBody(null);
                }else{ //successfull call
                    apiResponse.setResponseCode("00");
                    apiResponse.setMessage(pdslResponse.getString("responseDescription"));
                    apiResponse.setResponseBody(pdslResponse);
                }
            } catch (JSONException ex) {
                java.util.logging.Logger.getLogger(Httpfunctions.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return apiResponse;
    }
}

