package com.restaurantrescue.service;

import com.restaurantrescue.model.ContactRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Service
public class ContactService {

    private static final Logger logger = LoggerFactory.getLogger(ContactService.class);
    private List<ContactRequest> contactRequests = new ArrayList<>();

    public boolean submitContact(ContactRequest request) {
        try {
            // Add timestamp to log
            logger.info("New contact submission at {}: {}", 
                       LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME), 
                       request.toString());

            // Store the request (in a real app, this would go to a database)
            contactRequests.add(request);

            // Here you could integrate with email service, CRM, etc.
            // For demo purposes, we're just logging

            return true;
        } catch (Exception e) {
            logger.error("Error processing contact request: ", e);
            return false;
        }
    }

    public List<ContactRequest> getAllContacts() {
        return new ArrayList<>(contactRequests);
    }

    public int getContactCount() {
        return contactRequests.size();
    }
}
