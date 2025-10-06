package com.aditya.Application.dto.soap;

import jakarta.xml.bind.annotation.*;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {"requestId", "data"})
@XmlRootElement(name = "AdapterRequest", namespace = "http://example.com/adapter")
public class AdapterRequest {

    @XmlElement(required = true)
    private String requestId;

    @XmlElement(required = true)
    private String data;

    // Getters and setters
    public String getRequestId() { return requestId; }
    public void setRequestId(String requestId) { this.requestId = requestId; }

    public String getData() { return data; }
    public void setData(String data) { this.data = data; }
}
