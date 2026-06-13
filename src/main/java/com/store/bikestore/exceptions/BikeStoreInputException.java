package com.store.bikestore.exceptions;

import com.store.bikestore.utility.BikeStoreError;

public class BikeStoreInputException extends BikeStoreException{

    public BikeStoreInputException(BikeStoreError error){
        super(error);
    }

    public BikeStoreInputException(String msg){
        super(msg);
    }

//    public BikeStoreInputException(Error error){
//        super(error);
//    }

    public BikeStoreInputException(String msg, BikeStoreError error){
        super(msg, error);
    }
}
