package com.salesforce.sync.consumer.service;

import com.salesforce.sync.consumer.model.Contact;
import com.salesforce.sync.consumer.repository.ContactRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumerService {

    private static final Logger logger = LoggerFactory.getLogger(KafkaConsumerService.class);
    private final ContactRepository contactRepository;

    public KafkaConsumerService(ContactRepository contactRepository) {
        this.contactRepository = contactRepository;
    }

    @KafkaListener(topics = "${app.kafka.topic}", groupId = "crm-consumer-group")
    public void consume(Contact contact) {
        logger.info("Received contact ID: {} | Name: {}", contact.getId(), contact.getName());
        
        // Save to PostgreSQL (Upsert operation)
        contactRepository.save(contact);
        
        logger.info("Saved contact ID: {} to Database.", contact.getId());
    }
}