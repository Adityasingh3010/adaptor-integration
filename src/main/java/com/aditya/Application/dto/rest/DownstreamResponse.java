package com.aditya.Application.dto.rest;

import com.fasterxml.jackson.annotation.JsonProperty;

public class DownstreamResponse {

    @JsonProperty("message")
    private String message;

    @JsonProperty("status")
    private String status;

    // Constructors
    public DownstreamResponse() {}

    public DownstreamResponse(String message, String status) {
        this.message = message;
        this.status = status;
    }

    // Getters and setters
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
