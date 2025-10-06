package com.aditya.Application.service;

import com.aditya.Application.dto.rest.DownstreamResponse;
import com.aditya.Application.dto.rest.RestRequest;
import com.aditya.Application.dto.rest.RestResponse;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;


@Service
public class DownstreamRestClient {

    private final RestTemplate restTemplate;

    @Value("${downstream.api.baseurl}")
    private String downstreamBaseUrl;

    public DownstreamRestClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public DownstreamResponse callDownstreamApi() {
        String url = downstreamBaseUrl + "/downstream-call";

        ResponseEntity<DownstreamResponse> response = restTemplate.exchange(
                url,
                HttpMethod.GET,
                null,
                DownstreamResponse.class
        );

        return response.getBody();
    }
}