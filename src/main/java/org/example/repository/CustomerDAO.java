package org.example.repository;

import org.example.entity.Customer;

import java.util.List;

public interface CustomerDAO {
    void save(Customer customer);
    List<Customer> findAll();
    Customer findByEmail(String email);
    void deleteByName(String name);
    boolean existsByName(String name);
}
