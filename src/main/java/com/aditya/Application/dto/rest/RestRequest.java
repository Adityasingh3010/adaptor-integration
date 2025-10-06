package com.aditya.Application.dto.rest;

import com.fasterxml.jackson.annotation.JsonProperty;

public class RestRequest {

    @JsonProperty("request_id")
    private String requestId;

    @JsonProperty("payload")
    private String payload;

    // Constructors
    public RestRequest() {}

    public RestRequest(String requestId, String payload) {
        this.requestId = requestId;
        this.payload = payload;
    }

    // Getters and setters
    public String getRequestId() { return requestId; }
    public void setRequestId(String requestId) { this.requestId = requestId; }

    public String getPayload() { return payload; }
    public void setPayload(String payload) { this.payload = payload; }
}