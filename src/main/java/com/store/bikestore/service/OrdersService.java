package com.store.bikestore.service;

import com.store.bikestore.mapper.OrderMapper;
import com.store.bikestore.model.dto.OrdersDTO;
import com.store.bikestore.model.entities.Customers;
import com.store.bikestore.model.entities.Orders;
import com.store.bikestore.model.entities.Staffs;
import com.store.bikestore.model.entities.Stores;
import com.store.bikestore.repository.CustomersRepository;
import com.store.bikestore.repository.OrdersRepository;
import com.store.bikestore.repository.StaffsRepository;
import com.store.bikestore.repository.StoresRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrdersService {


    private final CustomersRepository customersRepository;


    private final StaffsRepository staffsRepository;


    private final StoresRepository storesRepository;

    private final OrdersRepository ordersRepository;
    private final OrderMapper orderMapper;

    @Autowired
    OrdersService(OrdersRepository ordersRepository,OrderMapper orderMapper,StoresRepository storesRepository,CustomersRepository customersRepository, StaffsRepository staffsRepository ){
        this.ordersRepository = ordersRepository;
        this.orderMapper = orderMapper;
        this.staffsRepository = staffsRepository;
        this.customersRepository = customersRepository;
        this.storesRepository = storesRepository;

    }

    public List<OrdersDTO> getAllOrders() {
       List<Orders> ordersList = ordersRepository.findAll();

        return ordersList.stream().map(orderMapper::toDto)
                .collect(Collectors.toList());
    }

    public OrdersDTO createOrders(OrdersDTO ordersDTO){
        Customers customers = customersRepository.findById(ordersDTO.getCustomerId()).orElseThrow();
        Staffs staffs = staffsRepository.findById(ordersDTO.getStaffId()).orElseThrow();
        Stores stores = storesRepository.findById(ordersDTO.getStoreId()).orElseThrow();
        Orders orders = orderMapper.toEntity(ordersDTO, customers,staffs,stores);
        ordersRepository.save(orders);
        return ordersDTO;
    }

    public String deleteById(Integer id) {
        Orders order = ordersRepository.findById(id).orElseThrow();
        if(order!=null){
            ordersRepository.deleteById(id);
            return "Order with " + id + "successfully deleted";
        }
        else {
            return "Order Not Found";
        }
    }
}
