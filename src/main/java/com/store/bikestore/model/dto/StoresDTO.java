package com.store.bikestore.model.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class StoresDTO {

    @NotBlank
    private String storeName;

    @Size(max = 25)
    private String phone;

    @Email
    private String email;
    private String street;

//    @Size(max = 10)
//    private String state;
//
//    @Size(max = 5)
//    private String zipCode;

}
