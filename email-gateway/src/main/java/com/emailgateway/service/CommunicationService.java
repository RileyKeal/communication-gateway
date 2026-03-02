package com.emailgateway.service;

import com.emailgateway.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CommunicationService {

    @Autowired
    private EmailService emailService;

    @Autowired
    private SmsService smsService;

    public MessageResponse sendMessage(MessageRequest request) {
        if ("email".equalsIgnoreCase(request.getType())) {
            EmailRequest emailRequest = new EmailRequest();
            emailRequest.setTo(java.util.Arrays.asList(request.getTo()));
            emailRequest.setFrom(request.getFrom());
            emailRequest.setSubject(request.getSubject());
            emailRequest.setBody(request.getBody());
            
            EmailResponse emailResponse = emailService.sendEmail(emailRequest);
            return new MessageResponse(
                emailResponse.isSuccess(),
                emailResponse.getMessageId(),
                emailResponse.getMessage(),
                "email"
            );
        } else if ("sms".equalsIgnoreCase(request.getType())) {
            SmsRequest smsRequest = new SmsRequest();
            smsRequest.setTo(request.getTo());
            smsRequest.setFrom(request.getFrom());
            smsRequest.setBody(request.getBody());
            
            SmsResponse smsResponse = smsService.sendSms(smsRequest);
            return new MessageResponse(
                smsResponse.isSuccess(),
                smsResponse.getMessageId(),
                smsResponse.getMessage(),
                "sms"
            );
        } else {
            return new MessageResponse(
                false,
                null,
                "Invalid message type. Use 'email' or 'sms'",
                request.getType()
            );
        }
    }
}
