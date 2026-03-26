package OnlineShoppingSystem;

import java.sql.*;
import java.util.*;

public class ProductDAO {

    public List<CART> cartList = new ArrayList<>();

    // Add Product
    public void addProduct(String name, double price, int stock) {
        try {
            Connection con = DBConnection.getConnection();
            String query = "INSERT INTO products(name, price, stock) VALUES (?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, name);
            ps.setDouble(2, price);
            ps.setInt(3, stock);

            ps.executeUpdate();
            System.out.println("Product Added Successfully");

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // View Products
    public void viewProducts() {
        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM products");

            while (rs.next()) {
                System.out.println(rs.getInt(1) + " | " +
                                   rs.getString(2) + " | " +
                                   rs.getDouble(3) + " | " +
                                   rs.getInt(4));
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // Add to Cart
    public void addToCart(int id, int qty) {
        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM products WHERE id=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                int stock = rs.getInt("stock");

                if (stock >= qty) {
                    String name = rs.getString("name");
                    double price = rs.getDouble("price");

                    cartList.add(new CART(id, name, price, qty));
                    System.out.println("Added to Cart ✅");
                } else {
                    System.out.println("Not enough stock ❌");
                }
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // View Cart
    public void viewCart() {
        double total = 0;

        System.out.println("\n----- CART -----");

        for (CART c : cartList) {
            double sub = c.price * c.stock;
            total += sub;

            System.out.println("Product: " + c.name +
                    " | Qty: " + c.stock +
                    " | Amount: " + sub);
        }

        System.out.println("Total = " + total);
    }

    // ✅ FINAL BILL (SINGLE TABLE)
    public void generateBill(String customerName, String paymentMethod) {
        try {
            Connection con = DBConnection.getConnection();
            double total = 0;

            for (CART c : cartList) {
                total += c.price * c.stock;
            }

            int billId = new Random().nextInt(1000);

            System.out.println("\n===== BILL =====");
            System.out.println("Customer: " + customerName);
            System.out.println("Payment: " + paymentMethod);

            for (CART c : cartList) {

                double sub = c.price * c.stock;

                String query = "INSERT INTO bill_data(bill_id, customer_name, payment_method, product_id, product_name, stock, price, total) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
                PreparedStatement ps = con.prepareStatement(query);

                ps.setInt(1, billId);
                ps.setString(2, customerName);
                ps.setString(3, paymentMethod);
                ps.setInt(4, c.id);
                ps.setString(5, c.name);
                ps.setInt(6, c.stock);
                ps.setDouble(7, c.price);
                ps.setDouble(8, total);

                ps.executeUpdate();

                // Update stock
                String update = "UPDATE products SET stock=stock-? WHERE id=?";
                PreparedStatement ps2 = con.prepareStatement(update);
                ps2.setInt(1, c.stock);
                ps2.setInt(2, c.id);
                ps2.executeUpdate();

                System.out.println(c.name + " x " + c.stock + " = " + sub);
            }

            System.out.println("-------------------");
            System.out.println("TOTAL BILL = " + total);
            System.out.println("Bill Saved Successfully ✅");

            cartList.clear();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // Delete Product
    public void deleteProduct(int id) {
        try {
            Connection con = DBConnection.getConnection();

            String query = "DELETE FROM products WHERE id=?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Product Deleted Successfully ✅");
            } else {
                System.out.println("Product Not Found ❌");
            }

        } catch (Exception e) {
            e.printStackTrace();   // 🔥 IMPORTANT (to see error)
        }
    }
}