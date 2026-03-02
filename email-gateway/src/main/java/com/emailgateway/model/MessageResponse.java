package com.emailgateway.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class MessageResponse {
    private boolean success;
    private String messageId;
    private String message;
    private String type; // "email" or "sms"
}
