package org.example.repository;

import org.example.entity.Customer;

import java.sql.SQLException;
import java.util.List;

public interface CustomerDAO {
    void save(Customer customer) throws SQLException;
    List<Customer> findAll() throws SQLException;
    Customer findByEmail(String email) throws SQLException;
    void deleteByName(String name) throws SQLException;
    boolean existsByName(String name) throws SQLException;

}
