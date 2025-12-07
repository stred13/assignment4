package com.lut.assignemnt4.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;
import java.util.UUID;

@Entity
@Table
@Builder
@Getter
@Setter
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

    @OneToMany(mappedBy = "book", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrderItem> orderItems;

    public Book() {

    }
}
