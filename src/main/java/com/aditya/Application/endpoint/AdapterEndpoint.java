package com.aditya.Application.endpoint;

import com.aditya.Application.dto.rest.DownstreamResponse;
import com.aditya.Application.dto.rest.RestRequest;
import com.aditya.Application.dto.rest.RestResponse;
import com.aditya.Application.dto.soap.AdapterRequest;
import com.aditya.Application.dto.soap.AdapterResponse;
import com.aditya.Application.service.DownstreamRestClient;
import com.aditya.Application.service.TransformerService;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

@Endpoint
public class AdapterEndpoint {

    private static final String NAMESPACE_URI = "http://example.com/adapter";

    private final TransformerService transformerService;
    private final DownstreamRestClient restClient;

    public AdapterEndpoint(TransformerService transformerService, DownstreamRestClient restClient) {
        this.transformerService = transformerService;
        this.restClient = restClient;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "AdapterRequest")
    @ResponsePayload
    public AdapterResponse handleAdapterRequest(@RequestPayload AdapterRequest request) {
        // 1. Call downstream REST API (GET request)
        DownstreamResponse downstreamResponse = restClient.callDownstreamApi();

        // 2. Transform REST response to SOAP
        AdapterResponse soapResponse = transformerService.restToSoap(downstreamResponse, request.getRequestId());

        return soapResponse;
    }
}
