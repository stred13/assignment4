package com.example.assignment4_1.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.List;

@Document(collection = "bookorder")
@Data
public class BookOrder {
    @Id
    private String id;
    private String orderId;
    private String customerId;
    private LocalDateTime orderDate;
    private String status;
}
