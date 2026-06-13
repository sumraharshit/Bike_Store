package com.store.bikestore.utility;

import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.security.core.authority.SimpleGrantedAuthority;

import com.store.bikestore.utility.RoleType.*;

public class RolePermissionMapping {

	private static final Map<RoleType,Set<PermissionType>> map = Map.of(
			RoleType.STAFF, Set.of(PermissionType.STAFF_READ, PermissionType.STAFF_WRITE),
			RoleType.MANAGER, Set.of(PermissionType.STAFF_READ, PermissionType.STAFF_WRITE, PermissionType.MANAGER_WRITE, PermissionType.MANAGER_READ),
			RoleType.ADMIN, Set.of(PermissionType.ORDER_READ, PermissionType.OREDER_WRITE,PermissionType.STAFF_READ, PermissionType.STAFF_WRITE, PermissionType.MANAGER_WRITE, PermissionType.MANAGER_READ)
			);
			

	    public static Set<SimpleGrantedAuthority> getAuthoritiesForRole(RoleType role) {
	        return map.get(role).stream()
	                .map(permission -> new SimpleGrantedAuthority(permission.getPermission()))
	                .collect(Collectors.toSet());
	    }
}
