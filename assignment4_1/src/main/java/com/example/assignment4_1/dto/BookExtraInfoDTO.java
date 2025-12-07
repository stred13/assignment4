package com.example.assignment4_1.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookExtraInfoDTO implements Serializable {

    private String bookId;
    private List<String> tags = new ArrayList<>();
    private String supplierId;
}
