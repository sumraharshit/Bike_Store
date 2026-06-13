package com.store.bikestore.utility;

public enum BikeStoreErrorCode {
    ORDER_ID_REQUIRED("Er1003", "Order Id is required."),
    MANDATORY_FIELDS("Er1001","OrderId and Associate Id are Mandatory Fields");

    private final String errorCode;
    private final String errorMsg;

    BikeStoreErrorCode(String errorCode, String errorMsg){
        this.errorCode = errorCode;
        this.errorMsg = errorMsg;
    }

    public String getErrorCode(){
        return errorCode;
    }

    public String getErrorMsg(){
        return errorMsg;
    }
}
