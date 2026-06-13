package com.store.bikestore.utility;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class ErrorMessage {

	private int httpStatusCode;
	private String description;
	private String message;

	
	
}
