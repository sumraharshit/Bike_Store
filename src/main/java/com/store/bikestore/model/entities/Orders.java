package com.store.bikestore.model.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.Date;

@Entity
@Table(name="orders")
@Data
public class Orders {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer orderId;

    @ManyToOne(cascade = {CascadeType.REMOVE,CascadeType.MERGE}, fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id")
    private Customers customers;


    private Byte orderStatus;


    private Date orderDate;


    private Date requiredDate;

    private Date shippedDate;

    @ManyToOne(cascade = {CascadeType.REMOVE,CascadeType.MERGE})
    @JoinColumn(name="store_id")
    private Stores stores;

    @ManyToOne
    @JoinColumn(name = "staff_id")
    private Staffs staffs;
}
