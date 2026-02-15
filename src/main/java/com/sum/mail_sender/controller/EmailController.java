package com.sum.mail_sender.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.sum.mail_sender.service.EmailService;

@RestController
public class EmailController {

    @Autowired
    private EmailService service;

    @PostMapping("/email")
    public ResponseEntity<?> sendEmail(@RequestBody Map<String, String> request) {
        String recipient = request.get("recipient");
        String body = request.get("body");
        String subject = request.get("subject");

        service.sendEmail(recipient, body, subject);

        return new ResponseEntity<>("Email sent", HttpStatus.OK);
    }
}
