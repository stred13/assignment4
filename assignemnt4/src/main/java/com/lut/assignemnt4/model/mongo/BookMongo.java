package com.lut.assignemnt4.model.mongo;

import jakarta.persistence.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Document(collection = "book")
public class BookMongo {
    @Id
    private String id;
    private String bookId;
    private String title;
    private String author;
    private String genre;
    private Double price;
    private Integer stock;

    private List<String> tags;

    private List<Review> reviews;

    public static class Review {
        private String customerId;
        private Integer rating;
        private String comment;
        // getters and setters
    }

}
