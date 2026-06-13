package com.store.bikestore.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.store.bikestore.model.entities.Stores;



@Repository
public interface StoresRepository extends JpaRepository<Stores, Integer> {



}
