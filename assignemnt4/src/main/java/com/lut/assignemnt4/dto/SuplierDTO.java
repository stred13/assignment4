package com.lut.assignemnt4.dto;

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
public class SuplierDTO implements Serializable {

    //private String supplierId;
    private String name;
    private String contactEmail;
    private String phone;

    private List<String> bookIds = new ArrayList<>();
}
