package com.store.bikestore.repository;

import jakarta.persistence.criteria.CriteriaBuilder;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.store.bikestore.model.entities.Staffs;

@Repository
public interface StaffsRepository extends JpaRepository<Staffs,Integer> {
}
