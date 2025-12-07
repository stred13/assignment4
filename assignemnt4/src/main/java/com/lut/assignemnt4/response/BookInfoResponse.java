package com.lut.assignemnt4.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BookInfoResponse implements Serializable {

    private String bookId;
    private String title;
    private String author;
    private String genre;

    private Double price;

    private List<String> tags = new ArrayList<>();
}
