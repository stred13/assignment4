package com.lut.assignemnt4.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Builder
@Data
public class BookExtraInfoDTO {

    private String bookId;
    private List<String> tags;
    private String supplierId;
}
