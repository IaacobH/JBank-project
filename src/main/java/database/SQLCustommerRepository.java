package database;

import model.Customer;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SQLCustommerRepository {

    public static int addCustommer(Customer customer) {

        try (Connection connection = DatabaseConnection.getConnection()) {

            String sql = "INSERT INTO customers (name, lastname, dni, password) VALUES (?, ?, ?, ?)";

            try(PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

                ps.setString(1, customer.getName());
                ps.setString(2, customer.getLastName());
                ps.setString(3, customer.getDni());
                ps.setString(4, customer.getPassWord());

                ps.executeUpdate();

                ResultSet rs = ps.getGeneratedKeys();

                if (rs.next()) {
                    int id = rs.getInt(1);
                    return id;
                }
            }
            return -1;
        }catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    public static List<Customer> findAll(){
        List<Customer> customers = new ArrayList<>();

        try (Connection connection = DatabaseConnection.getConnection()) {
            String sql = "SELECT * FROM customers";
            try (PreparedStatement ps = connection.prepareStatement(sql)) {
                ResultSet resultset = ps.executeQuery();
                while (resultset.next()) {
                    int id = resultset.getInt("id");
                    String name = resultset.getString("name");
                    String lastname = resultset.getString("lastname");
                    String dni = resultset.getString("dni");
                    String password = resultset.getString("password");

                    Customer c = new Customer(name, lastname, dni, password);
                    c.setId(id);

                    customers.add(c);
                }
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return customers;
    }
}
