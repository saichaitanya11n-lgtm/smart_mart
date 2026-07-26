package dao;

import db.DBConnection;

import java.sql.*;

public class OrderDAO {

    Connection con = DBConnection.getConnection();

    // Create Order
    public int createOrder(int customerId) {

        int orderId = 0;

        String query = "INSERT INTO Orders(customer_id, order_date) VALUES (?, CURDATE())";

        try {

            PreparedStatement ps = con.prepareStatement(query, Statement.RETURN_GENERATED_KEYS);

            ps.setInt(1, customerId);

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();

            if (rs.next()) {
                orderId = rs.getInt(1);
            }

            System.out.println("Order Created Successfully. Order ID: " + orderId);

        } catch (Exception e) {
            System.out.println(e);
        }

        return orderId;
    }

    // Add Product to Order
    public void addProductToOrder(int orderId, int productId, int quantity) {

        try {

            // Check Product
            String productQuery = "SELECT price, stock FROM Products WHERE product_id=?";

            PreparedStatement ps1 = con.prepareStatement(productQuery);
            ps1.setInt(1, productId);

            ResultSet rs = ps1.executeQuery();

            if (rs.next()) {

                double price = rs.getDouble("price");
                int stock = rs.getInt("stock");

                if (stock < quantity) {

                    System.out.println("Insufficient Stock.");
                    return;

                }

                double totalPrice = price * quantity;

                // Insert into Order_Items
                String insertQuery = "INSERT INTO Order_Items(order_id, product_id, quantity, price) VALUES (?, ?, ?, ?)";

                PreparedStatement ps2 = con.prepareStatement(insertQuery);

                ps2.setInt(1, orderId);
                ps2.setInt(2, productId);
                ps2.setInt(3, quantity);
                ps2.setDouble(4, totalPrice);

                ps2.executeUpdate();

                // Update Stock
                String updateQuery = "UPDATE Products SET stock = stock - ? WHERE product_id=?";

                PreparedStatement ps3 = con.prepareStatement(updateQuery);

                ps3.setInt(1, quantity);
                ps3.setInt(2, productId);

                ps3.executeUpdate();

                System.out.println("Product Added Successfully.");

            } else {

                System.out.println("Product Not Found.");

            }

        } catch (Exception e) {

            System.out.println(e);

        }

    }

    // Calculate Total Bill
    public void calculateBill(int orderId) {

        String query = "SELECT SUM(price) AS total FROM Order_Items WHERE order_id=?";

        try {

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, orderId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("--------------------------------");
                System.out.println("Total Bill : ₹" + rs.getDouble("total"));
                System.out.println("--------------------------------");

            }

        } catch (Exception e) {

            System.out.println(e);

        }

    }

    // Print Invoice
    public void printInvoice(int orderId) {

        String query = "SELECT p.product_name, oi.quantity, oi.price " +
                       "FROM Order_Items oi " +
                       "INNER JOIN Products p " +
                       "ON oi.product_id = p.product_id " +
                       "WHERE oi.order_id=?";

        try {

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, orderId);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n========== INVOICE ==========");
            System.out.println("Order ID : " + orderId);
            System.out.println("------------------------------");

            double total = 0;

            while (rs.next()) {

                System.out.println(
                        rs.getString("product_name")
                                + " | Qty : "
                                + rs.getInt("quantity")
                                + " | ₹"
                                + rs.getDouble("price"));

                total += rs.getDouble("price");
            }

            System.out.println("------------------------------");
            System.out.println("Grand Total : ₹" + total);
            System.out.println("==============================");

        } catch (Exception e) {

            System.out.println(e);

        }

    }

}