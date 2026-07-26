package dao;

import db.DBConnection;
import model.Customer;

import java.sql.*;
import java.util.ArrayList;

public class CustomerDAO {

    Connection con = DBConnection.getConnection();

    // Add Customer
    public void addCustomer(Customer customer) {

        String query = "INSERT INTO Customers(customer_name, phone, email, city) VALUES (?, ?, ?, ?)";

        try {
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, customer.getCustomerName());
            ps.setString(2, customer.getPhone());
            ps.setString(3, customer.getEmail());
            ps.setString(4, customer.getCity());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Customer Added Successfully.");
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // View All Customers
    public void viewCustomers() {

        String query = "SELECT * FROM Customers";

        try {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            System.out.println("\n------ Customer List ------");

            while (rs.next()) {

                System.out.println(
                        rs.getInt("customer_id") + " | " +
                        rs.getString("customer_name") + " | " +
                        rs.getString("phone") + " | " +
                        rs.getString("email") + " | " +
                        rs.getString("city"));

            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // Search Customer
    public void searchCustomer(int id) {

        String query = "SELECT * FROM Customers WHERE customer_id=?";

        try {

            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("Customer ID : " + rs.getInt("customer_id"));
                System.out.println("Name        : " + rs.getString("customer_name"));
                System.out.println("Phone       : " + rs.getString("phone"));
                System.out.println("Email       : " + rs.getString("email"));
                System.out.println("City        : " + rs.getString("city"));

            } else {

                System.out.println("Customer Not Found.");

            }

        } catch (Exception e) {
            System.out.println(e);
        }

    }

    // Update Customer
    public void updateCustomer(Customer customer) {

        String query = "UPDATE Customers SET customer_name=?, phone=?, email=?, city=? WHERE customer_id=?";

        try {

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, customer.getCustomerName());
            ps.setString(2, customer.getPhone());
            ps.setString(3, customer.getEmail());
            ps.setString(4, customer.getCity());
            ps.setInt(5, customer.getCustomerId());

            int rows = ps.executeUpdate();

            if (rows > 0) {

                System.out.println("Customer Updated Successfully.");

            } else {

                System.out.println("Customer Not Found.");

            }

        } catch (Exception e) {

            System.out.println(e);

        }

    }

    // Delete Customer
    public void deleteCustomer(int id) {

        String query = "DELETE FROM Customers WHERE customer_id=?";

        try {

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                System.out.println("Customer Deleted Successfully.");

            } else {

                System.out.println("Customer Not Found.");

            }

        } catch (Exception e) {

            System.out.println(e);

        }

    }

}