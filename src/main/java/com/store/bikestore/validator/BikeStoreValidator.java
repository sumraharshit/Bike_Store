package com.store.bikestore.validator;

import com.store.bikestore.exceptions.BikeStoreInputException;
import com.store.bikestore.utility.BikeStoreError;
import com.store.bikestore.utility.ErrorType;
import org.springframework.util.StringUtils;

import static com.store.bikestore.utility.BikeStoreErrorCode.ORDER_ID_REQUIRED;

public class BikeStoreValidator {

    public String getOrderId(String getOrderId) throws BikeStoreInputException{
        if(getOrderId.isEmpty()){
            throw new BikeStoreInputException(new BikeStoreError(ErrorType.ERROR,ORDER_ID_REQUIRED.getErrorCode(),ORDER_ID_REQUIRED.getErrorMsg()));
        }
        return getOrderId;
    }
}
