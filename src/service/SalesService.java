package service;

import db.DBConnection;

import java.sql.*;

public class SalesService {

    Connection con = DBConnection.getConnection();

    // Total Sales
    public void totalSales() {

        String query = "SELECT SUM(price) AS total_sales FROM Order_Items";

        try {

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            if (rs.next()) {

                System.out.println("\n===== TOTAL SALES =====");
                System.out.println("Total Sales : ₹" + rs.getDouble("total_sales"));

            }

        } catch (Exception e) {

            System.out.println(e);

        }
    }

    // Best Selling Product
    public void bestSellingProduct() {

        String query =
                "SELECT p.product_name, SUM(oi.quantity) AS total_quantity " +
                "FROM Order_Items oi " +
                "INNER JOIN Products p ON oi.product_id = p.product_id " +
                "GROUP BY p.product_name " +
                "ORDER BY total_quantity DESC LIMIT 1";

        try {

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            if (rs.next()) {

                System.out.println("\n===== BEST SELLING PRODUCT =====");
                System.out.println("Product : " + rs.getString("product_name"));
                System.out.println("Quantity Sold : " + rs.getInt("total_quantity"));

            }

        } catch (Exception e) {

            System.out.println(e);

        }

    }

    // Customer Purchase Report (INNER JOIN)
    public void customerPurchaseReport() {

        String query =
                "SELECT c.customer_name, o.order_id, o.order_date " +
                "FROM Customers c " +
                "INNER JOIN Orders o " +
                "ON c.customer_id = o.customer_id";

        try {

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            System.out.println("\n===== CUSTOMER PURCHASE REPORT =====");

            while (rs.next()) {

                System.out.println(
                        rs.getString("customer_name")
                        + " | Order ID : "
                        + rs.getInt("order_id")
                        + " | "
                        + rs.getDate("order_date"));

            }

        } catch (Exception e) {

            System.out.println(e);

        }

    }

    // Customers Without Orders (LEFT JOIN)
    public void customersWithoutOrders() {

        String query =
                "SELECT c.customer_name " +
                "FROM Customers c " +
                "LEFT JOIN Orders o " +
                "ON c.customer_id = o.customer_id " +
                "WHERE o.order_id IS NULL";

        try {

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            System.out.println("\n===== CUSTOMERS WITHOUT ORDERS =====");

            while (rs.next()) {

                System.out.println(rs.getString("customer_name"));

            }

        } catch (Exception e) {

            System.out.println(e);

        }

    }

    // Top Customers
    public void topCustomers() {

        String query =
                "SELECT c.customer_name, SUM(oi.price) AS total_purchase " +
                "FROM Customers c " +
                "INNER JOIN Orders o ON c.customer_id = o.customer_id " +
                "INNER JOIN Order_Items oi ON o.order_id = oi.order_id " +
                "GROUP BY c.customer_name " +
                "ORDER BY total_purchase DESC";

        try {

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            System.out.println("\n===== TOP CUSTOMERS =====");

            while (rs.next()) {

                System.out.println(
                        rs.getString("customer_name")
                        + " : ₹"
                        + rs.getDouble("total_purchase"));

            }

        } catch (Exception e) {

            System.out.println(e);

        }

    }

}