package com.store.bikestore.service;

import com.store.bikestore.exceptions.ResourceNotFoundException;
import com.store.bikestore.model.dto.CustomersDTO;
import com.store.bikestore.model.entities.Customers;
import com.store.bikestore.repository.CustomersRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CustomersService {

    private final CustomersRepository customersRepository;

    private final ModelMapper modelMapper;

    CustomersService(CustomersRepository customersRepository, ModelMapper modelMapper){
        this.customersRepository = customersRepository;
        this.modelMapper = modelMapper;
    }

    public CustomersDTO updateUserById(Integer id,String phoneNumber) {
         Customers result = customersRepository.findById(id).orElseThrow(
        ()-> new ResourceNotFoundException("Customer with" + id + "Cannot be found"));
         result.setPhone(phoneNumber);
         customersRepository.save(result);
         return modelMapper.map(result,CustomersDTO.class);
    }
}
