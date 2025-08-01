package org.example.service;

import org.example.entity.Customer;
import org.example.repository.CustomerDAO;

import java.sql.SQLException;
import java.util.List;

public class CustomerService implements ICustomerService {

    private final CustomerDAO customerDAO;

    public CustomerService(CustomerDAO customerDAO) {
        this.customerDAO = customerDAO;
    }

    @Override
    public void saveCustomer(Customer customer) throws SQLException {
        if (customer == null) {
            throw new IllegalArgumentException("Customer cannot be null");
        }
        if (customer.getId() == null) {
            Customer existingCustomer = customerDAO.findByEmail(customer.getEmail());
            if (existingCustomer != null) {
                throw new RuntimeException("Error: El email '" + customer.getEmail() + "' ya está registrado.");
            }
        } else {
            Customer existingCustomer = customerDAO.findByEmail(customer.getEmail());
            if (existingCustomer != null && !existingCustomer.getId().equals(customer.getId())) {
                 throw new RuntimeException("Error: El email '" + customer.getEmail() + "' ya está registrado para otro cliente.");
            }
        }

        customerDAO.save(customer);
    }

    @Override
    public List<Customer> findAllCustomers() throws SQLException {
        return customerDAO.findAll();
    }

    @Override
    public Customer findCustomerByEmail(String email) throws SQLException {
        return customerDAO.findByEmail(email);
    }

    @Override
    public void deleteCustomerByName(String name) throws SQLException {
        if (!customerDAO.existsByName(name)) {
            throw new RuntimeException("Error: No se puede eliminar. No se encontró un cliente con el nombre '" + name + "'.");
        }
        customerDAO.deleteByName(name);
    }

    @Override
    public boolean customerExistsByName(String name) throws SQLException {
        return customerDAO.existsByName(name);
    }
}
