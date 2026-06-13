package com.store.bikestore.model.dto;

import com.store.bikestore.model.entities.Customers;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrdersDTO {

//    private Integer orderId;

    private Integer customerId;

    @NotNull
    private Byte orderStatus;

    @NotNull
    private Date orderDate;

    @NotNull
    private Date requiredDate;

    private Date shippedDate;

    @NotNull
    private Integer storeId;

    @NotNull
    private Integer staffId;
}
