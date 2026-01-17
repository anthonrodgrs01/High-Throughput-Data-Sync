package com.salesforce.sync.producer.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Contact {
    
    private String id;
    private String name;
    private String email;

    // Map the snake_case JSON field to camelCase Java field
    @JsonProperty("updated_at")
    private String updatedAt;
}