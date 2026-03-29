package com.example.JavaMailApp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/mail")
public class EmailController {

    @Autowired
    private EmailService emailService;

    // Simple Email API
    @GetMapping("/send")
    public String sendSimpleMail(@RequestParam String to,
            @RequestParam String subject,@RequestParam String text)
 {

        return emailService.sendSimpleMail(to, subject, text);
    }

    // Email with Attachment API
    @PostMapping("/send-attachment")
    public String sendMailWithAttachment(
            @RequestParam String to,
            @RequestParam String subject,
            @RequestParam String text,
            @RequestParam String path) {

        return emailService.sendMailWithAttachment(to, subject, text, path);
    }
}