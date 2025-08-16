package com.fooddelivery.service;

import com.fooddelivery.model.Food;
import java.util.List;

public interface FoodService {
    List<Food> findAll();
    void placeOrder(int foodId, String customerName, String mobileNumber, String address);
    void viewOrderSummary();
    void removeItem(int orderId);
}
