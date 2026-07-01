package database;

import model.Customer;

import java.sql.*;

public class SQLCustommerRepository {

    public static int addCustommer(Customer customer) {

        try (Connection connection = DatabaseConnection.getConnection()) {

            String sql = "INSERT INTO customer (name, last_name, dni, password) VALUES (?, ?, ?, ?)";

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
}
