package com.store.bikestore.utility;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public enum PermissionType {

	STAFF_READ("staff:read"),
	STAFF_WRITE("staff:write"),
	CUSTOMER_READ("customer:read"),
	CUSTOMER_WRITE("custmer:write"),
	MANAGER_READ("manager:read"),
	MANAGER_WRITE("manager:write"),
	ORDER_READ("order:write"),
	OREDER_WRITE("order:read");
	
	private final String permission;
	
	
}
