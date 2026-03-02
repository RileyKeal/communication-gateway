package com.emailgateway.service;

import com.emailgateway.model.EmailRequest;
import com.emailgateway.model.EmailResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import software.amazon.awssdk.services.sesv2.SesV2Client;
import software.amazon.awssdk.services.sesv2.model.Body;
import software.amazon.awssdk.services.sesv2.model.Content;
import software.amazon.awssdk.services.sesv2.model.Destination;
import software.amazon.awssdk.services.sesv2.model.EmailContent;
import software.amazon.awssdk.services.sesv2.model.Message;
import software.amazon.awssdk.services.sesv2.model.SendEmailRequest;
import software.amazon.awssdk.services.sesv2.model.SendEmailResponse;

@Slf4j
@Service
@RequiredArgsConstructor
public class SesEmailService implements EmailService {

    private final SesV2Client sesV2Client;

    @Override
    public EmailResponse sendEmail(EmailRequest request) {
        try {
            log.info("Sending email to: {}", request.getTo());

            // Build destination
            Destination destination = Destination.builder()
                    .toAddresses(request.getTo())
                    .ccAddresses(request.getCc())
                    .bccAddresses(request.getBcc())
                    .build();

            // Build body
            Body.Builder bodyBuilder = Body.builder();
            if (request.isHtml()) {
                bodyBuilder.html(Content.builder().data(request.getBody()).build());
            } else {
                bodyBuilder.text(Content.builder().data(request.getBody()).build());
            }
            Body body = bodyBuilder.build();

            // Build message
            Message message = Message.builder()
                    .subject(Content.builder().data(request.getSubject()).build())
                    .body(body)
                    .build();

            // Build email content
            EmailContent emailContent = EmailContent.builder()
                    .simple(message)
                    .build();

            // Build and send request
            SendEmailRequest sendEmailRequest = SendEmailRequest.builder()
                    .fromEmailAddress(request.getFrom())
                    .destination(destination)
                    .content(emailContent)
                    .build();

            SendEmailResponse response = sesV2Client.sendEmail(sendEmailRequest);

            log.info("Email sent successfully. MessageId: {}", response.messageId());

            return EmailResponse.builder()
                    .success(true)
                    .messageId(response.messageId())
                    .message("Email sent successfully")
                    .timestamp(System.currentTimeMillis())
                    .build();

        } catch (Exception e) {
            log.error("Failed to send email", e);
            return EmailResponse.builder()
                    .success(false)
                    .message("Failed to send email: " + e.getMessage())
                    .timestamp(System.currentTimeMillis())
                    .build();
        }
    }
}
