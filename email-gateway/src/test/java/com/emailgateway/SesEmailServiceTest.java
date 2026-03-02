package com.emailgateway;

import com.emailgateway.model.EmailRequest;
import com.emailgateway.model.EmailResponse;
import com.emailgateway.service.SesEmailService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.test.context.SpringBootTest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Arrays;

@Slf4j
@SpringBootTest
public class SesEmailServiceTest {

    @Autowired
    private SesEmailService sesEmailService;

    @Test
    public void testSendSimpleEmail() {
        EmailRequest request = new EmailRequest();
        request.setFrom("your-verified-email@example.com");
        request.setTo(Arrays.asList("recipient@example.com"));
        request.setSubject("Test Email from SES");
        request.setBody("This is a test email from AWS SES");
        request.setHtml(false);

        EmailResponse response = sesEmailService.sendEmail(request);
        log.info("Response: {}", response);
    }

    @Test
    public void testSendHtmlEmail() {
        EmailRequest request = new EmailRequest();
        request.setFrom("your-verified-email@example.com");
        request.setTo(Arrays.asList("recipient@example.com"));
        request.setSubject("HTML Test Email");
        request.setBody("<h1>Hello</h1><p>This is an HTML email</p>");
        request.setHtml(true);

        EmailResponse response = sesEmailService.sendEmail(request);
        log.info("Response: {}", response);
    }

    @Test
    public void testSendEmailWithCcBcc() {
        EmailRequest request = new EmailRequest();
        request.setFrom("your-verified-email@example.com");
        request.setTo(Arrays.asList("recipient@example.com"));
        request.setCc(Arrays.asList("cc@example.com"));
        request.setBcc(Arrays.asList("bcc@example.com"));
        request.setSubject("Email with CC and BCC");
        request.setBody("Testing CC and BCC functionality");
        request.setHtml(false);

        EmailResponse response = sesEmailService.sendEmail(request);
        log.info("Response: {}", response);
    }
}
