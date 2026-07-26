package dao;

import db.DBConnection;
import model.Product;

import java.sql.*;

public class ProductDAO {

    Connection con = DBConnection.getConnection();

    // Add Product
    public void addProduct(Product product) {

        String query = "INSERT INTO Products(product_name, category, price, stock) VALUES (?, ?, ?, ?)";

        try {

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, product.getProductName());
            ps.setString(2, product.getCategory());
            ps.setDouble(3, product.getPrice());
            ps.setInt(4, product.getStock());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Product Added Successfully.");
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // View All Products
    public void viewProducts() {

        String query = "SELECT * FROM Products";

        try {

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            System.out.println("\n------ Product List ------");

            while (rs.next()) {

                System.out.println(
                        rs.getInt("product_id") + " | " +
                        rs.getString("product_name") + " | " +
                        rs.getString("category") + " | " +
                        rs.getDouble("price") + " | " +
                        rs.getInt("stock"));

            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // Search Product
    public void searchProduct(int id) {

        String query = "SELECT * FROM Products WHERE product_id=?";

        try {

            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("Product ID   : " + rs.getInt("product_id"));
                System.out.println("Product Name : " + rs.getString("product_name"));
                System.out.println("Category     : " + rs.getString("category"));
                System.out.println("Price        : " + rs.getDouble("price"));
                System.out.println("Stock        : " + rs.getInt("stock"));

            } else {

                System.out.println("Product Not Found.");

            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // Update Product
    public void updateProduct(Product product) {

        String query = "UPDATE Products SET product_name=?, category=?, price=?, stock=? WHERE product_id=?";

        try {

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, product.getProductName());
            ps.setString(2, product.getCategory());
            ps.setDouble(3, product.getPrice());
            ps.setInt(4, product.getStock());
            ps.setInt(5, product.getProductId());

            int rows = ps.executeUpdate();

            if (rows > 0) {

                System.out.println("Product Updated Successfully.");

            } else {

                System.out.println("Product Not Found.");

            }

        } catch (Exception e) {

            System.out.println(e);

        }
    }

    // Delete Product
    public void deleteProduct(int id) {

        String query = "DELETE FROM Products WHERE product_id=?";

        try {

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                System.out.println("Product Deleted Successfully.");

            } else {

                System.out.println("Product Not Found.");

            }

        } catch (Exception e) {

            System.out.println(e);

        }
    }
}