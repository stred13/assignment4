package com.lut.assignemnt4.model.sql;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;

import java.util.List;
import java.util.UUID;

@Entity
@Table
@Builder
@AllArgsConstructor
public class Book {
    @Id
    @GeneratedValue
    private UUID bookId;

    private String title;
    private String author;
    private String genre;

    @Column(nullable = false)
    private Double price;

    private Integer stock;

    @OneToMany(mappedBy = "book", cascade = CascadeType.ALL)
    private List<OrderItem> orderItems;

    public Book() {

    }
}
