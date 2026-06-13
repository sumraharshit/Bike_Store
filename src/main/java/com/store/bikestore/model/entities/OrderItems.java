package com.store.bikestore.model.entities;


import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

import com.store.bikestore.compositeClass.OrderId;

@Entity
@Table(name = "order_items")
@Data
public class OrderItems {

    @EmbeddedId
   private OrderId orderId;

    @NotNull
    private Integer productId;

    @NotNull
    private Integer quantity;

    @NotNull
    @Column(precision = 10, scale = 2)
    private BigDecimal listPrice;

    @NotNull
    @Column(precision = 4, scale = 2)
    private BigDecimal discount;
}
