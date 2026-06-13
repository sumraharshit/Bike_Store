package com.store.bikestore.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.store.bikestore.model.entities.Customers;


@Repository
public interface CustomersRepository extends JpaRepository<Customers,Integer> {

}
