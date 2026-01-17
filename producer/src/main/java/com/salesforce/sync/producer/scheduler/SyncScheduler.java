package com.salesforce.sync.producer.scheduler;

import com.salesforce.sync.producer.client.CrmClient;
import com.salesforce.sync.producer.model.Contact;
import com.salesforce.sync.producer.service.KafkaProducerService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class SyncScheduler {

    private static final Logger logger = LoggerFactory.getLogger(SyncScheduler.class);

    private final CrmClient crmClient;
    private final KafkaProducerService kafkaProducerService;

    public SyncScheduler(CrmClient crmClient, KafkaProducerService kafkaProducerService) {
        this.crmClient = crmClient;
        this.kafkaProducerService = kafkaProducerService;
    }

    // Runs every X milliseconds as defined in application.properties
    @Scheduled(fixedRateString = "${app.sync.interval-ms}")
    public void runSync() {
        logger.info("--- Starting Sync Cycle ---");
        
        List<Contact> contacts = crmClient.fetchContacts();
        
        if (contacts.isEmpty()) {
            logger.warn("No contacts fetched (Source might be down or returned empty).");
            return;
        }

        logger.info("Fetched {} contacts. Pushing to Kafka...", contacts.size());

        for (Contact contact : contacts) {
            kafkaProducerService.send(contact);
        }

        logger.info("--- Sync Cycle Complete ---");
    }
}