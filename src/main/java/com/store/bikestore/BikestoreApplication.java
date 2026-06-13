package com.store.bikestore;

import org.modelmapper.ModelMapper;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class BikestoreApplication {

	public static void main(String[] args) {
		SpringApplication.run(BikestoreApplication.class, args);
	}

    @Bean
    public ModelMapper getModelMapper(){
        return new ModelMapper();
    }
}
