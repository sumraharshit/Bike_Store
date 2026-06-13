package com.store.bikestore.model.entities;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "stores")
@Data
public class Stores {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Integer storeId;
    private String storeName;
    private String phone;
    private String email;
    private String street;
    private String state;
    private String zipCode;

}
