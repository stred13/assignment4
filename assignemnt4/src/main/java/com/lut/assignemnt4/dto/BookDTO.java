package com.lut.assignemnt4.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookDTO implements Serializable {

    private String title;
    private String author;
    private String genre;

    private Double price;

    private List<String> tags = new ArrayList<>();
    private String supplierId;
}
