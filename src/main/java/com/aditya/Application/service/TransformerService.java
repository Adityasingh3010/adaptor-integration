package com.aditya.Application.service;

import com.aditya.Application.dto.rest.DownstreamResponse;
import com.aditya.Application.dto.rest.RestRequest;
import com.aditya.Application.dto.rest.RestResponse;
import com.aditya.Application.dto.soap.AdapterRequest;
import com.aditya.Application.dto.soap.AdapterResponse;
import org.springframework.stereotype.Service;

@Service
public class TransformerService {

    public AdapterResponse restToSoap(DownstreamResponse downstreamResponse, String requestId) {
        AdapterResponse soapResponse = new AdapterResponse();
        soapResponse.setResponseId(requestId);
        soapResponse.setResult(downstreamResponse.getMessage());
        soapResponse.setStatus(downstreamResponse.getStatus());
        return soapResponse;
    }
}