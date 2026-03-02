package com.emailgateway.controller;

import com.emailgateway.model.MessageRequest;
import com.emailgateway.model.MessageResponse;
import com.emailgateway.service.CommunicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/message")
public class CommunicationController {

    @Autowired
    private CommunicationService communicationService;

    @PostMapping("/send")
    public ResponseEntity<MessageResponse> sendMessage(@RequestBody MessageRequest request) {
        MessageResponse response = communicationService.sendMessage(request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Communication Gateway is running");
    }
}
