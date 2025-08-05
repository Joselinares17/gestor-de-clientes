package org.example.service;

import org.example.entity.Customer;

import java.sql.SQLException;
import java.util.List;

public interface ICustomerService {
    void saveCustomer(Customer customer);
    List<Customer> findAllCustomers();
    Customer findCustomerByEmail(String email);
    void deleteCustomerByName(String name);
    boolean existsCustomerByName(String name);
}
