package com.emailgateway.model;

import lombok.Data;

@Data
public class MessageRequest {
    private String type; // "email" or "sms"
    private String to;
    private String from;
    private String subject; // for email
    private String body;
}
