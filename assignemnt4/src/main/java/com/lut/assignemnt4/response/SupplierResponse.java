package com.lut.assignemnt4.response;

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
public class SupplierResponse implements Serializable {
    private String id;

    private String name;
    private String contactEmail;
    private String phone;

    private List<String> bookIds = new ArrayList<>();
}
