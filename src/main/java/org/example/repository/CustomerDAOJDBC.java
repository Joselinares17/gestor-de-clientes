package org.example.repository;

import org.example.entity.Customer;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class CustomerDAOJDBC implements CustomerDAO {
    private final Connection connection;

    public CustomerDAOJDBC(Connection connection) {
        this.connection = connection;
    }

    @Override
    public void save(Customer customer) {
        if (customer.getId() == null) {
            String sql = """
            INSERT INTO clientes (nombre, apellido, email, telefono)
            VALUES (?, ?, ?, ?)
            """;

            try (PreparedStatement stmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                stmt.setString(1, customer.getName());
                stmt.setString(2, customer.getLastName());
                stmt.setString(3, customer.getEmail());
                stmt.setString(4, customer.getPhone());

                stmt.executeUpdate();

                ResultSet rs = stmt.getGeneratedKeys();
                if (rs.next()) {
                    customer.setId(rs.getLong(1));
                }
            } catch (SQLException e) {
                throw new RuntimeException("Error al guardar el nuevo cliente", e);
            }
        }
    }

    @Override
    public List<Customer> findAll() {
        String sql = "SELECT * FROM clientes";
        List<Customer> customers = new ArrayList<>();

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                customers.add(buildCustomer(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al buscar los clientes", e);
        }
        return customers;
    }

    @Override
    public Customer findByEmail(String email) {
        String sql = "SELECT * FROM clientes WHERE email = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, email);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return buildCustomer(rs);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al buscar el cliente por email", e);
        }
        return null;
    }

    @Override
    public void deleteByName(String name) {
        String sql = "DELETE FROM clientes WHERE nombre = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, name);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error al eliminar el cliente", e);
        }
    }

    @Override
    public boolean existsByName(String name) {
        String sql = "SELECT 1 FROM clientes WHERE nombre = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, name);
            ResultSet rs = stmt.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            throw new RuntimeException("Error al verificar si existe el cliente por nombre", e);
        }
    }

    private Customer buildCustomer(ResultSet rs) throws SQLException {
        Customer customer = new Customer();
        customer.setId(rs.getLong("id"));
        customer.setName(rs.getString("nombre"));
        customer.setLastName(rs.getString("apellido"));
        customer.setEmail(rs.getString("email"));
        customer.setPhone(rs.getString("telefono"));
        return customer;
    }
}
