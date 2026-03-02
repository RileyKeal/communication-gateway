package com.emailgateway.service;

import com.emailgateway.model.EmailRequest;
import com.emailgateway.model.EmailResponse;

public interface EmailService {
    EmailResponse sendEmail(EmailRequest request);
}
