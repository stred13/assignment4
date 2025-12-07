package com.lut.assignemnt4.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Builder
@Data
public class CustomerWishListDTO {

    String customerId;
    List<String> booksIds;

}
