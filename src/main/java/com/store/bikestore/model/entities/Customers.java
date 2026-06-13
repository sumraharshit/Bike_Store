package com.store.bikestore.model.entities;

import com.store.bikestore.security.User;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "customers")
@Getter
@Setter
@Builder
public class Customers {

    @Id
 //@GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer customerId;

    private String firstName; 

    private String lastName;
    private String phone;
    private String email;
    private String street;
    private String city;
    private String state;
    private String zipCode;
    
    @OneToOne
    @MapsId
    @JoinColumn(name="user_id", referencedColumnName ="id")
    private User user;
	
}
