package com.example.assignment4_1.dto;

import lombok.Builder;

import java.util.List;

@Builder
public class CustomerWishListDTO {

    String customerId;
    List<String> booksIds;

}
