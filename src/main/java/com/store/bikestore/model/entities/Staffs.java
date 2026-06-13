package com.store.bikestore.model.entities;

import com.store.bikestore.security.User;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "staffs")
@Data
public class Staffs {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer staffId;

    private String firstName;

    private String lastName;
    private String email;
    private String phone;
    private Boolean active;

    @ManyToOne(cascade=CascadeType.ALL)
    @JoinColumn(name = "store_id")
    private Stores stores;

    private Integer managerId;
    
    @OneToOne
    @MapsId
    private User user;
}
