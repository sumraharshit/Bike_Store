package com.store.bikestore.model.dto;

import jakarta.persistence.Column;

import jakarta.validation.constraints.NotNull;
import lombok.Data;


import java.math.BigDecimal;

@Data
public class OrdersItemsDTO {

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

