package com.store.bikestore.controller;

import com.store.bikestore.model.dto.OrdersDTO;
import com.store.bikestore.service.OrdersService;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrdersController {

    private final OrdersService ordersService;

    @Autowired
    OrdersController(OrdersService ordersService){
        this.ordersService = ordersService;
    }

    @GetMapping("/all")
    public List<OrdersDTO> getAllOrders(){
       return ordersService.getAllOrders();
    }

    @PostMapping("/createOrder")
    public OrdersDTO createOrder(@RequestBody OrdersDTO ordersDTO){
       return ordersService.createOrders(ordersDTO);
    }

    @DeleteMapping("/deleteOrder/{id}")
    public ResponseEntity<String> deleteOrderById(@PathVariable Integer id){
        return new ResponseEntity<>(ordersService.deleteById(id), HttpStatus.OK);
    }
}
