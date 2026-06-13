package com.store.bikestore.service;

import com.store.bikestore.model.dto.StoresDTO;
import com.store.bikestore.model.entities.Stores;
import com.store.bikestore.repository.StoresRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StoresService {

    @Autowired
    private StoresRepository storesRepository;

    @Autowired
    private ModelMapper modelMapper;

    public List<StoresDTO> allStores(){
        List<Stores> stores = storesRepository.findAll();
        List<StoresDTO> result = stores.stream().map(s->modelMapper.map(s,StoresDTO.class)).collect(Collectors.toList());
        return result;
    }

    public void createStore(Stores store){
         storesRepository.save(store);
    }
}
