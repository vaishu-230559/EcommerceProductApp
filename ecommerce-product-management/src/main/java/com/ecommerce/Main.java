package com.ecommerce;

import com.ecommerce.dao.*;
import com.ecommerce.model.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ProductDAO pdao = new ProductDAO();
        CustomerDAO cdao = new CustomerDAO();
        OrderDAO odao = new OrderDAO();

        while (true) {
            System.out.println("\n=== E-Commerce System ===");
            System.out.println("1. Add Product");
            System.out.println("2. View Products");
            System.out.println("3. Add Customer");
            System.out.println("4. View Customers");
            System.out.println("5. Place Order");
            System.out.println("6. Exit");

            int choice = sc.nextInt();

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Name: ");
                        String pname = sc.next();
                        System.out.print("Price: ");
                        double price = sc.nextDouble();
                        System.out.print("Stock: ");
                        int stock = sc.nextInt();
                        pdao.addProduct(new Product(pname, price, stock));
                        break;

                    case 2:
                        pdao.viewProducts();
                        break;

                    case 3:
                        System.out.print("Name: ");
                        String cname = sc.next();
                        System.out.print("Email: ");
                        String email = sc.next();
                        cdao.addCustomer(new Customer(cname, email));
                        break;

                    case 4:
                        cdao.viewCustomers();
                        break;

                    case 5:
                        System.out.print("Customer ID: ");
                        int cid = sc.nextInt();
                        System.out.print("Product ID: ");
                        int pid = sc.nextInt();
                        System.out.print("Quantity: ");
                        int qty = sc.nextInt();
                        odao.placeOrder(new Order(cid, pid, qty));
                        break;

                    case 6:
                        System.exit(0);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}