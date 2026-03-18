package com.ecommerce.dao;

import com.ecommerce.DBConnection;
import com.ecommerce.model.Order;
import java.sql.*;

public class OrderDAO {

    public void placeOrder(Order o) throws Exception {
        Connection con = DBConnection.getConnection();

        // Check stock
        PreparedStatement check = con.prepareStatement(
            "SELECT stock FROM products WHERE id=?");
        check.setInt(1, o.getProductId());
        ResultSet rs = check.executeQuery();

        if (rs.next() && rs.getInt("stock") >= o.getQuantity()) {

            // Insert order
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO orders(customer_id, product_id, quantity) VALUES (?, ?, ?)");
            ps.setInt(1, o.getCustomerId());
            ps.setInt(2, o.getProductId());
            ps.setInt(3, o.getQuantity());
            ps.executeUpdate();

            // Update stock
            PreparedStatement update = con.prepareStatement(
                "UPDATE products SET stock = stock - ? WHERE id=?");
            update.setInt(1, o.getQuantity());
            update.setInt(2, o.getProductId());
            update.executeUpdate();

            System.out.println("Order Placed!");
        } else {
            System.out.println("Insufficient Stock!");
        }
    }
}