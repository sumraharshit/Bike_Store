package com.store.bikestore.security;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
//@NoArgsConstructor
@Data
public class SignupResponseDto {
 private Integer userid;
 
 private String username;
}
