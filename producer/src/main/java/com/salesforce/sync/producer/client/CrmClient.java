package com.salesforce.sync.producer.client;

import com.salesforce.sync.producer.model.Contact;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.Collections;
import java.util.List;

@Service
public class CrmClient {

    private static final Logger logger = LoggerFactory.getLogger(CrmClient.class);
    private final RestClient restClient;

    public CrmClient(@Value("${app.source.url}") String sourceUrl) {
        this.restClient = RestClient.builder()
                .baseUrl(sourceUrl)
                .build();
    }

    public List<Contact> fetchContacts() {
        try {
            logger.info("Fetching contacts from CRM Source...");
            
            // We use ParameterizedTypeReference because we are fetching a List of objects
            return restClient.get()
                    .retrieve()
                    .body(new ParameterizedTypeReference<List<Contact>>() {});

        } catch (Exception e) {
            // This catches the 500 errors from our Mock API
            logger.error("Failed to fetch data from CRM Source: {}", e.getMessage());
            // Return empty list so the application keeps running and tries again later
            return Collections.emptyList();
        }
    }
}