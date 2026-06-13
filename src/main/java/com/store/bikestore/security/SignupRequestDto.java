package com.store.bikestore.security;

import java.util.HashSet;
import java.util.Set;

import com.store.bikestore.utility.RoleType;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.EnumeratedValue;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class SignupRequestDto {

	private String username;
	private String password;
	
	private String firstName;
	private String lastName;
	
	@Enumerated(EnumType.STRING)
	private Set<RoleType> role = new HashSet<RoleType>();
}
