package com.store.bikestore.utility;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.io.Serializable;

@Data
@AllArgsConstructor
public class BikeStoreError implements Serializable {

    private ErrorType error;
    private String code;
    private String message;


}
