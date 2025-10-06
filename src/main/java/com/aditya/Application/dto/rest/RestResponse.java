package com.aditya.Application.dto.rest;

import com.fasterxml.jackson.annotation.JsonProperty;

public class RestResponse {

    @JsonProperty("response_id")
    private String responseId;

    @JsonProperty("data")
    private String data;

    @JsonProperty("status_code")
    private String statusCode;

    // Getters and setters
    public String getResponseId() { return responseId; }
    public void setResponseId(String responseId) { this.responseId = responseId; }

    public String getData() { return data; }
    public void setData(String data) { this.data = data; }

    public String getStatusCode() { return statusCode; }
    public void setStatusCode(String statusCode) { this.statusCode = statusCode; }
}

