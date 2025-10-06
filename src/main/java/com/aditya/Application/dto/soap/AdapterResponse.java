package com.aditya.Application.dto.soap;

import jakarta.xml.bind.annotation.*;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {"responseId", "result", "status"})
@XmlRootElement(name = "AdapterResponse", namespace = "http://example.com/adapter")
public class AdapterResponse {

    @XmlElement(required = true)
    private String responseId;

    @XmlElement(required = true)
    private String result;

    @XmlElement(required = true)
    private String status;

    // Getters and setters
    public String getResponseId() { return responseId; }
    public void setResponseId(String responseId) { this.responseId = responseId; }

    public String getResult() { return result; }
    public void setResult(String result) { this.result = result; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}