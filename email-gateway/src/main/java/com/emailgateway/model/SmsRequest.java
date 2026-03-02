package com.emailgateway.model;

import lombok.Data;

@Data
public class SmsRequest {
    private String to;
    private String from;
    private String body;
}
