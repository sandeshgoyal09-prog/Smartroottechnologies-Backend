package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import com.example.demo.entities.Client;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class EmailService {
    
    private static final Logger logger = LoggerFactory.getLogger(EmailService.class);
    
    @Autowired
    private JavaMailSender javaMailSender;
    
    @Value("${app.email.recipient1}")
    private String recipient1;
    
    @Value("${app.email.recipient2}")
    private String recipient2;

    @Value("${app.email.recipient3}")
    private String recipient3;
    
    @Value("${app.email.fromAddress}")
    private String fromAddress;
    
    //Send email notification when a new client is added
    public void sendClientNotification(Client client) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(fromAddress);
            message.setTo(recipient1, recipient2, recipient3);
            message.setSubject("New Client Registration - " + client.getFullName());
            message.setText(buildEmailContent(client));
            
            javaMailSender.send(message);
            logger.info("Email sent successfully for client: " + client.getId());
        } catch (Exception e) {
            logger.error("Failed to send email for client: " + client.getId(), e);
        }
    }
    
    //Build the email content with client details
    private String buildEmailContent(Client client) {
        StringBuilder content = new StringBuilder();
        content.append("Hello,\n\n");
        content.append("A new client has registered. Here are the details:\n\n");
        content.append("=== CLIENT DETAILS ===\n");
        content.append("Name: ").append(client.getFullName()).append("\n");
        content.append("Email: ").append(client.getEmail()).append("\n");
        content.append("Phone Number: ").append(client.getPhoneNumber()).append("\n");
        content.append("Company Name: ").append(client.getCompanyName()).append("\n");
        content.append("Service of Interest: ").append(client.getServiceOfInterest()).append("\n");
        content.append("Requirements: ").append(client.getRequirements()).append("\n");
        content.append("Client ID: ").append(client.getId()).append("\n");
        content.append("\n======================\n\n");
        content.append("Please follow up with the client accordingly.\n\n");
        content.append("Best Regards,\n");
        content.append("Smart Root Technologies Team");
        
        return content.toString();
    }
}
