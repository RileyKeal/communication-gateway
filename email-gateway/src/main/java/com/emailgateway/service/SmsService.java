package com.emailgateway.service;

import com.emailgateway.model.SmsRequest;
import com.emailgateway.model.SmsResponse;

public interface SmsService {
    SmsResponse sendSms(SmsRequest request);
}
