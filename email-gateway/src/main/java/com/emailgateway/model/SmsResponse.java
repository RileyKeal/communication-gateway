package com.emailgateway.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class SmsResponse {
    private boolean success;
    private String messageId;
    private String message;
}
