package com.lut.assignemnt4.dto;

import jakarta.persistence.Column;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CustomerDTO {

    private String name;

    private String email;

    private String address;

}
