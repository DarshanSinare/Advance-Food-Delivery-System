package com.fooddelivery.service;

import com.fooddelivery.model.Food;
import com.fooddelivery.util.DBConnection;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class FoodServiceImpl implements FoodService {
    @Override
    public List<Food> findAll() {
        List<Food> menu = new ArrayList<>();
        try (Connection con = DBConnection.getDBConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM Menu")) {

            while (rs.next()) {
                menu.add(new Food(rs.getInt("id"), rs.getString("name"), rs.getDouble("price")));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return menu;
    }

    @Override
    public void placeOrder(int foodId, String customerName, String mobileNumber, String address) {
        try (Connection con = DBConnection.getDBConnection();
             Statement stmt = con.createStatement()) {

            String query = String.format(
                "INSERT INTO Orders (food_id, customer_name, mobile_number, address) VALUES (%d, '%s', '%s', '%s')",
                foodId, customerName, mobileNumber, address
            );
            stmt.executeUpdate(query);
            System.out.println("Order placed successfully for " + customerName + "!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void viewOrderSummary() {
        try (Connection con = DBConnection.getDBConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(
                 "SELECT o.id AS order_id, m.name AS food_name, m.price AS food_price, " +
                 "o.customer_name, o.mobile_number, o.address " +
                 "FROM Orders o " +
                 "JOIN Menu m ON o.food_id = m.id"
             )) {

            System.out.println("Order Summary:");
            System.out.println("Order ID | Food Name      | Price   | Customer Name    | Mobile Number | Address");
            System.out.println("-------------------------------------------------------------------------------");

            while (rs.next()) {
                int orderId = rs.getInt("order_id");
                String foodName = rs.getString("food_name");
                double foodPrice = rs.getDouble("food_price");
                String customerName = rs.getString("customer_name");
                String mobileNumber = rs.getString("mobile_number");
                String address = rs.getString("address");

                System.out.printf("%-8d | %-14s | Rs%.2f | %-16s | %-12s | %-20s%n",
                                  orderId, foodName, foodPrice, customerName, mobileNumber, address);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void removeItem(int orderId) {
        try (Connection con = DBConnection.getDBConnection();
             Statement stmt = con.createStatement()) {

            int rowsAffected = stmt.executeUpdate("DELETE FROM Orders WHERE id = " + orderId);

            if (rowsAffected > 0) {
                System.out.println("Order with ID " + orderId + " removed successfully!");
            } else {
                System.out.println("Order with ID " + orderId + " does not exist.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
