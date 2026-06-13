package com.store.bikestore.security;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class LoginResponseDto {

	private String jwt;
	private Integer userId;
}
