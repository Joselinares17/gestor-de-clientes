package org.example;

import org.example.config.HibernateConfig;
import org.example.entity.Customer;
import org.example.repository.CustomerDAO;
import org.example.repository.CustomerDAOHibernate;
import org.example.service.CustomerService;
import org.example.service.ICustomerService;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) throws SQLException {
        CustomerDAO customerDAO = new CustomerDAOHibernate();
        ICustomerService customerService = new CustomerService(customerDAO);

        System.out.println("---- Creando base de datos inicial de clientes... ----");
        List<Customer> initialCustomers = new ArrayList<>();
        initialCustomers.add(new Customer("Juan", "Perez", "juan.perez@gmail.com", "111222333"));
        initialCustomers.add(new Customer("Maria", "Lopez", "maria.lopez@gmail.com", "444555666"));
        initialCustomers.add(new Customer("Carlos", "Gomez", "carlos.gomez@gmail.com", "777888999"));
        initialCustomers.add(new Customer("Laura", "Martinez", "laura.martinez@gmail.com", "123456789"));

        for (Customer customer : initialCustomers) {
            try {
                if (!customerService.existsCustomerByName(customer.getName())) {
                    customerService.saveCustomer(customer);
                    System.out.println("Cliente guardado: " + customer.getName());
                } else {
                    System.out.println("Cliente ya existe: " + customer.getName());
                }
            } catch (RuntimeException e) {
                System.err.println("Error al guardar cliente: " + e.getMessage());
            }
        }
        System.out.println("----------------------------------------------------\n");

        System.out.println("CASO DE USO 1: Probar findAll()");
        System.out.println("---- Clientes en la base de datos: ----");
        customerService.findAllCustomers().forEach(System.out::println);
        System.out.println("----------------------------------------------------\n");

        System.out.println("CASO DE USO 2: Probar findByEmail()");
        System.out.println("---- Buscando a maria.lopez@gmail.com ----");
        Customer foundCustomer = customerService.findCustomerByEmail("maria.lopez@gmail.com");
        System.out.println("Cliente encontrado: " + foundCustomer);
        System.out.println("---- Buscando a un cliente que no existe (noexiste@gmail.com) ----");
        Customer notFoundCustomer = customerService.findCustomerByEmail("noexiste@gmail.com");
        System.out.println("Cliente encontrado: " + notFoundCustomer);

        System.out.println("----------------------------------------------------\n");

        System.out.println("CASO DE USO 3: Probar deleteByName()");
        System.out.println("---- Eliminando a Carlos Gomez ----");
        try {
            customerService.deleteCustomerByName("Carlos");
            System.out.println("Carlos Gomez eliminado.");
        } catch (RuntimeException e) {
            System.err.println(e.getMessage());
        }
        System.out.println("---- Intentando eliminar a un cliente que no existe (Pedro) ----");
        try {
            customerService.deleteCustomerByName("Pedro");
        } catch (RuntimeException e) {
            System.err.println(e.getMessage());
        }
        System.out.println("----------------------------------------------------\n");

        System.out.println("CASO DE USO 4: Probar findAll() después de eliminar");
        System.out.println("---- Clientes restantes en la base de datos: ----");
        customerService.findAllCustomers().forEach(System.out::println);
        System.out.println("----------------------------------------------------\n");
        HibernateConfig.shutdown();
    }
}
