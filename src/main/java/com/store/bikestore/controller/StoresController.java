package com.store.bikestore.controller;

import com.store.bikestore.model.dto.StoresDTO;
import com.store.bikestore.model.entities.Stores;
import com.store.bikestore.service.StoresService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/stores")
public class StoresController {

    private final StoresService service;

    @Autowired
    public StoresController(StoresService service){
        this.service = service;
    }

    @GetMapping("/all")
    public ResponseEntity<List<StoresDTO>> getAllStore(){
        return new ResponseEntity<>(service.allStores(), HttpStatus.OK);
    }

    @PostMapping("/createStore")
    public void createStore(@RequestBody Stores store){
         service.createStore(store);
    }


}
