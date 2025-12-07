package com.example.assignment4_1.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Document(collection = "wishlist")
@Data
public class WishList {
    @Id
    private String id;

    private String customerId;

    private List<String> bookIds = new ArrayList<>();

}
