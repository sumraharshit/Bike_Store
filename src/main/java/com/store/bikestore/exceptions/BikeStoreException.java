package com.store.bikestore.exceptions;

import com.store.bikestore.utility.BikeStoreError;
import lombok.Getter;

@Getter
public class BikeStoreException extends RuntimeException{

    private final BikeStoreError error;

    protected BikeStoreException(BikeStoreError error){
        super();
        this.error = error;
    }

    public BikeStoreException(String msg){
        super(msg);
        this.error = null;
    }

    public BikeStoreException(String msg, BikeStoreError error){
        super(msg);
        this.error = error;
    }


}
