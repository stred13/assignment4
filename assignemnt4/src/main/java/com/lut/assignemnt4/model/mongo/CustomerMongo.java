package com.lut.assignemnt4.model.mongo;

import jakarta.persistence.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "customer")
public class CustomerMongo {
    @Id
    private String id;
    private String customerId;
    private String name;
    private String email;
    private String phone;

    private Address address;
    private Integer loyaltyPoints;

    // Nested value object
    public static class Address {
        private String street;
        private String city;
        private String country;
        // getters and setters
    }

    // getters and setters

}
