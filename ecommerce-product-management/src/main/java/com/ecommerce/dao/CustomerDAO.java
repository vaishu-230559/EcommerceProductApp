package com.ecommerce.dao;

import com.ecommerce.DBConnection;
import com.ecommerce.model.Customer;
import java.sql.*;

public class CustomerDAO {

    public void addCustomer(Customer c) throws Exception {
        Connection con = DBConnection.getConnection();
        String query = "INSERT INTO customers(name, email) VALUES (?, ?)";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setString(1, c.getName());
        ps.setString(2, c.getEmail());
        ps.executeUpdate();
        System.out.println("Customer Added!");
    }

    public void viewCustomers() throws Exception {
        Connection con = DBConnection.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM customers");

        while (rs.next()) {
            System.out.println(rs.getInt("id") + " | " +
                    rs.getString("name") + " | " +
                    rs.getString("email"));
        }
    }
}