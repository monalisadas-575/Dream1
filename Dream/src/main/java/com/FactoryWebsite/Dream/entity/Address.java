package com.FactoryWebsite.Dream.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Address {

    private String city;
    private String district;
    private String state;
    private Integer pinCode;
}
