package com.example.assignment4_1.model;

import lombok.Builder;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Document(collection = "book")
@Data
@Builder
public class Book {
    @Id
    private String id;
    private String bookId;

    private List<String> tags;


}
