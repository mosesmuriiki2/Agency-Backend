package com.tl.spotcash.agencybanking.adapter;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.solab.iso8583.IsoMessage;
import com.tl.spotcash.agencybanking.adapter.ISO.Iso8583serverinvoker;
import com.tl.spotcash.agencybanking.adapter.ISO.IsoResponseProcessor;
import com.tl.spotcash.agencybanking.adapter.ISO.models.ParentServiceMapper;
import com.tl.spotcash.agencybanking.adapter.SOAP.Spotcash.WebserviceResponseProcessor;
import com.tl.spotcash.agencybanking.crudservice.CrudTransactionController;
import com.tl.spotcash.agencybanking.custommodels.CbsRequestData;
import com.tl.spotcash.agencybanking.custommodels.IsoResponseMapper;
import com.tl.spotcash.agencybanking.custommodels.ResponseCodes;
import com.tl.spotcash.agencybanking.entity.SpTransTempTable;
import com.tl.spotcash.agencybanking.entity.SpVpnclientsConfigs;
import com.tl.spotcash.agencybanking.xiputils.CorebankingResponse;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.env.Environment;

import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;

/**
 *
 * @author babaliam
 */
public class CorebankingSystemInvokerImpl {

    private static final Logger LOGGER = LoggerFactory.getLogger(CorebankingSystemInvokerImpl.class);
    private CrudTransactionController crudTransactions;

    public CorebankingSystemInvokerImpl(CrudTransactionController crudTransactions) {
        this.crudTransactions = crudTransactions;
    }

    /**
     *
     * @param pos_cbs_request_data
     * @return
     * @throws IOException
     * @throws Exception
     */
    public CorebankingResponse callCBS(CbsRequestData pos_cbs_request_data, Environment environment) throws IOException, Exception {
        CorebankingResponse corebankingresponse = new CorebankingResponse();
        LOGGER.info("CLIENT ID TO FETCH FROM CBS "+pos_cbs_request_data.getClientId());

        SpVpnclientsConfigs cbs_client_config_data = crudTransactions.fetch_vpn_configs(new BigInteger(pos_cbs_request_data.getClientId()));
        LOGGER.info("cbs endpoint type : "+cbs_client_config_data.getCbsEndpointType());
        switch (cbs_client_config_data.getCbsEndpointType().toUpperCase()) {
            case "ISO":
                LOGGER.info("ENDPOINT_IS_ISO");
                ParentServiceMapper respoMapper;
                ObjectMapper mapper = new ObjectMapper();
                respoMapper = mapper.readValue(cbs_client_config_data.getIsoParseParams(), ParentServiceMapper.class);
                JSONObject resobj = new JSONObject(cbs_client_config_data.getApiParams());
                LOGGER.info("SERVICE ID >>> " + pos_cbs_request_data.getServiceId());
                LOGGER.info("CbsRequestData >>> " + pos_cbs_request_data.toString());
                String isoObject = resobj.getJSONObject("service_id").getJSONObject(pos_cbs_request_data.getServiceId()).optString("FIELDS");
                JSONObject j8583innerjsonObj = new JSONObject(isoObject);

                Iso8583serverinvoker isoresponseString = new Iso8583serverinvoker(j8583innerjsonObj, pos_cbs_request_data, cbs_client_config_data, respoMapper);
                IsoMessage isoMessage = isoresponseString.createISO();
                IsoResponseMapper theresponse = isoresponseString.sendRequest(isoMessage);

                if (theresponse != null) {
                    LOGGER.info("RECEIVED RESPONSE MAP OBJECT:>>> " + theresponse);
                    corebankingresponse = new IsoResponseProcessor(crudTransactions, pos_cbs_request_data).processISOmapData(respoMapper, theresponse);
                } else {
                    corebankingresponse.setCorebankingResponseCode(ResponseCodes.SYSTEM_ERROR.getResponsecode());   // Xip transaction response code for connection time out
                    corebankingresponse.setPOSresponsecode("3344"); // Xip response code for connection time out
                    corebankingresponse.setCorebankingResponseDescription("Connection timed out");
                    SpTransTempTable transatempObj = new SpTransTempTable();

                    transatempObj.setId(new BigDecimal(pos_cbs_request_data.getTranstemptableid()));
                    transatempObj.setRespCode(ResponseCodes.SYSTEM_ERROR.getResponsecode());
                    transatempObj.setOriginalTxnId(pos_cbs_request_data.getTransactionId());
                    transatempObj.setDescription("Connection to CBS failed");
                    transatempObj.setTrxStatus(BigInteger.valueOf(2));
                    crudTransactions.updateTransTempTable(transatempObj);
                    LOGGER.error("ERROR COMMUNICATING WITH CBS # CONNECTION TIME OUT POSSIBLY");
                }
                break;
            case "T24":
                break;
            case "SOAP":
                LOGGER.info("ENDPOINT_IS_SOAP");
                corebankingresponse = new WebserviceResponseProcessor(crudTransactions, environment).process_soap_requests(pos_cbs_request_data, cbs_client_config_data);
                break;
            default:
                break;
        }
        return corebankingresponse;
    }

    public CorebankingResponse callCbs(CbsRequestData pos_cbs_request_data, Environment environment) throws Exception {
        CorebankingResponse corebankingresponse = new CorebankingResponse();
        LOGGER.info("CLIENT ID TO FETCH FROM CBS " + pos_cbs_request_data.getClientId());

        SpVpnclientsConfigs cbs_client_config_data = crudTransactions.fetch_vpn_configs(new BigInteger(pos_cbs_request_data.getClientId()));

        switch (cbs_client_config_data.getCbsEndpointType().toUpperCase()) {
            case "ISO":
                LOGGER.info("ENDPOINT_IS_ISO");
                ParentServiceMapper respoMapper;
                ObjectMapper mapper = new ObjectMapper();
                respoMapper = mapper.readValue(cbs_client_config_data.getIsoParseParams(), ParentServiceMapper.class);
                JSONObject resobj = new JSONObject(cbs_client_config_data.getApiParams());
                LOGGER.info("SERVICE ID >>> " + pos_cbs_request_data.getServiceId());
                LOGGER.info("CbsRequestData >>> " + pos_cbs_request_data.toString());
                String isoObject = resobj.getJSONObject("service_id").getJSONObject(pos_cbs_request_data.getServiceId()).optString("FIELDS");
                JSONObject j8583innerjsonObj = new JSONObject(isoObject);

                Iso8583serverinvoker isoresponseString = new Iso8583serverinvoker(j8583innerjsonObj, pos_cbs_request_data, cbs_client_config_data, respoMapper);
                IsoMessage isoMessage = isoresponseString.createISO();
                IsoResponseMapper theresponse = isoresponseString.sendRequest(isoMessage);

                if (theresponse != null) {
                    LOGGER.info("RECEIVED RESPONSE MAP OBJECT:>>> " + theresponse);
                    corebankingresponse = new IsoResponseProcessor(crudTransactions, pos_cbs_request_data).processISOmapData(respoMapper, theresponse);
                } else {
                    corebankingresponse.setCorebankingResponseCode(ResponseCodes.SYSTEM_ERROR.getResponsecode());
                    corebankingresponse.setPOSresponsecode("3344"); // Connection time out Response Code
                    corebankingresponse.setCorebankingResponseDescription("Connection timed out");
                    SpTransTempTable transatempObj = new SpTransTempTable();

                    transatempObj.setId(new BigDecimal(pos_cbs_request_data.getTranstemptableid()));
                    transatempObj.setRespCode(ResponseCodes.SYSTEM_ERROR.getResponsecode());
                    transatempObj.setOriginalTxnId(pos_cbs_request_data.getTransactionId());
                    transatempObj.setDescription("Connection to CBS failed");
                    transatempObj.setTrxStatus(BigInteger.valueOf(2));
                    crudTransactions.updateTransTempTable(transatempObj);
                    LOGGER.error("ERROR COMMUNICATING WITH CBS # CONNECTION TIME OUT POSSIBLY");
                }
                break;
            case "T24":
                break;
            case "SOAP":
                LOGGER.info("ENDPOINT_IS_SOAP");
                corebankingresponse = new WebserviceResponseProcessor(crudTransactions, environment).process_soap_requests(pos_cbs_request_data, cbs_client_config_data);
                break;
            default:
                break;
        }
        return corebankingresponse;
    }
}
