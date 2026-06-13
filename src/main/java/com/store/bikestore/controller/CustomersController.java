package com.store.bikestore.controller;

import com.store.bikestore.exceptions.ResourceNotFoundException;
import com.store.bikestore.model.dto.CustomersDTO;
import com.store.bikestore.service.CustomersService;
import org.hibernate.id.IntegralDataTypeHolder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/customers")
public class CustomersController {

    private final CustomersService customersService;

    @Autowired
    public CustomersController(CustomersService customersService){
        this.customersService = customersService;
    }

    @PatchMapping("/updateCustomer/{id}")
    public CustomersDTO updateUserById(@PathVariable Integer id, @RequestBody String phoneNumber) throws ResourceNotFoundException{
       return customersService.updateUserById(id, phoneNumber);
    }
}