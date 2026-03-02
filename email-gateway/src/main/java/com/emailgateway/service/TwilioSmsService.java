package com.emailgateway.service;

import com.emailgateway.model.SmsRequest;
import com.emailgateway.model.SmsResponse;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;
import org.springframework.stereotype.Service;

@Service
public class TwilioSmsService implements SmsService {

    @Override
    public SmsResponse sendSms(SmsRequest request) {
        try {
            Message message = Message.creator(
                new PhoneNumber(request.getTo()),
                new PhoneNumber(request.getFrom()),
                request.getBody()
            ).create();

            return new SmsResponse(
                true,
                message.getSid(),
                "SMS sent successfully"
            );
        } catch (Exception e) {
            return new SmsResponse(
                false,
                null,
                "Failed to send SMS: " + e.getMessage()
            );
        }
    }
}
