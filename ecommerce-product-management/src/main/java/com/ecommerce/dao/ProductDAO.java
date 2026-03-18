package com.ecommerce.dao;

import com.ecommerce.DBConnection;
import com.ecommerce.model.Product;
import java.sql.*;

public class ProductDAO {

    public void addProduct(Product p) throws Exception {
        Connection con = DBConnection.getConnection();
        String query = "INSERT INTO products(name, price, stock) VALUES (?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setString(1, p.getName());
        ps.setDouble(2, p.getPrice());
        ps.setInt(3, p.getStock());
        ps.executeUpdate();
        System.out.println("Product Added!");
    }

    public void viewProducts() throws Exception {
        Connection con = DBConnection.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM products");

        while (rs.next()) {
            System.out.println(rs.getInt("id") + " | " +
                    rs.getString("name") + " | " +
                    rs.getDouble("price") + " | " +
                    rs.getInt("stock"));
        }
    }
}