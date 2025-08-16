package com.fooddelivery;

import com.fooddelivery.model.Food;
import com.fooddelivery.service.FoodServiceImpl;

import java.util.List;
import java.util.Scanner;

public class FoodDeliveryApp {
    public static void main(String[] args) {
        FoodServiceImpl service = new FoodServiceImpl();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("Welcome to Food Delivery System!");
            System.out.println("1. View Menu");
            System.out.println("2. Place Order");
            System.out.println("3. View Order Summary");
            System.out.println("4. Remove Item");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    List<Food> menu = service.findAll();
                    for (Food food : menu) {
                        System.out.println(food);
                    }
                    break;

                case 2:
                    System.out.print("Enter the food ID to order: ");
                    int foodId = scanner.nextInt();
                    scanner.nextLine(); 
                    System.out.print("Enter your name: ");
                    String customerName = scanner.nextLine();
                    System.out.print("Enter your mobile number: ");
                    String mobileNumber = scanner.nextLine();
                    System.out.print("Enter your address: ");
                    String address = scanner.nextLine();
                    service.placeOrder(foodId, customerName, mobileNumber, address);
                    break;

                case 3:
                    service.viewOrderSummary();
                    break;

                case 4:
                    System.out.print("Enter the order ID to remove: ");
                    int orderId = scanner.nextInt();
                    service.removeItem(orderId);
                    break;

                case 5:
                    System.out.println("Thank you for using Food Delivery System!");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }

        scanner.close();
    }
}
