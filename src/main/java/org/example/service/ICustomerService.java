package org.example.service;

import org.example.entity.Customer;

import java.sql.SQLException;
import java.util.List;

public interface ICustomerService {
    void saveCustomer(Customer customer) throws SQLException;
    List<Customer> findAllCustomers() throws SQLException;
    Customer findCustomerByEmail(String email) throws SQLException;
    void deleteCustomerByName(String name) throws SQLException;
    boolean customerExistsByName(String name) throws SQLException;
}
