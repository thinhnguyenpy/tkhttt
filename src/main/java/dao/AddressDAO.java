package dao;

import model.Address;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AddressDAO {
    private String jdbcURL = "jdbc:mysql://localhost:3306/bookstore?useSSL=false";
    private String jdbcUsername = "root";
    private String jdbcPassword = "1";

    private static final String INSERT_ADDRESS_SQL = "INSERT INTO addresses (street, city, state, zip, customer_id) VALUES (?, ?, ?, ?, ?)";
    private static final String SELECT_ADDRESS_BY_ID = "SELECT id, street, city, state, zip, customer_id FROM addresses WHERE id = ?";
    private static final String SELECT_ADDRESSES_BY_CUSTOMER = "SELECT id, street, city, state, zip, customer_id FROM addresses WHERE customer_id = ?";

    protected Connection getConnection() {
        Connection connection = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(jdbcURL, jdbcUsername, jdbcPassword);
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return connection;
    }

    public void insertAddress(Address address) {
        try (Connection connection = getConnection();
             PreparedStatement ps = connection.prepareStatement(INSERT_ADDRESS_SQL)) {
            ps.setString(1, address.getStreet());
            ps.setString(2, address.getCity());
            ps.setString(3, address.getState());
            ps.setString(4, address.getZip());
            ps.setInt(5, address.getCustomerId());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Address getAddressById(int id) {
        Address address = null;
        try (Connection connection = getConnection();
             PreparedStatement ps = connection.prepareStatement(SELECT_ADDRESS_BY_ID)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                address = new Address();
                address.setId(rs.getInt("id"));
                address.setStreet(rs.getString("street"));
                address.setCity(rs.getString("city"));
                address.setState(rs.getString("state"));
                address.setZip(rs.getString("zip"));
                address.setCustomerId(rs.getInt("customer_id"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return address;
    }

    public List<Address> getAddressesByCustomer(int customerId) {
        List<Address> addresses = new ArrayList<>();
        try (Connection connection = getConnection();
             PreparedStatement ps = connection.prepareStatement(SELECT_ADDRESSES_BY_CUSTOMER)) {
            ps.setInt(1, customerId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Address address = new Address();
                address.setId(rs.getInt("id"));
                address.setStreet(rs.getString("street"));
                address.setCity(rs.getString("city"));
                address.setState(rs.getString("state"));
                address.setZip(rs.getString("zip"));
                address.setCustomerId(rs.getInt("customer_id"));
                addresses.add(address);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return addresses;
    }
}