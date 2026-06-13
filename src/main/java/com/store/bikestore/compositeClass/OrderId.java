package com.store.bikestore.compositeClass;

import jakarta.persistence.Embeddable;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Getter;

import java.io.Serializable;

@Embeddable
@Getter
@EqualsAndHashCode
public class OrderId implements Serializable {
    private Integer orderId;
    private Integer itemId;


}
