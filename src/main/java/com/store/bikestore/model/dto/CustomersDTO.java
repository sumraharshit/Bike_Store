package com.store.bikestore.model.dto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;


@Data
public class CustomersDTO {

    @NotBlank
    @Column(length = 255)
    private String firstName;

    @NotBlank
    @Column(length = 255)
    private String lastName;

    @Size(max = 25)
    private String phone;

    @NotBlank
    @Email
    private String email;


    private String street;

    @Size(max = 50)
    private String city;

    @Size(max = 25)
    private String state;

    @Size(max = 5)
    private String zipCode;


}
