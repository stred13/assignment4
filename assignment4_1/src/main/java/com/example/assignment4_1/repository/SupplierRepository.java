package com.example.assignment4_1.repository;

import com.example.assignment4_1.model.Supplier;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SupplierRepository extends CrudRepository<Supplier, String> {
}
