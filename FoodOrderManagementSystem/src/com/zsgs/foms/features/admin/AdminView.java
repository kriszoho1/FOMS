package com.zsgs.foms.features.admin;

import com.zsgs.foms.data.dto.FoodItem;
import com.zsgs.foms.data.dto.Order;
import com.zsgs.foms.data.dto.User;
import com.zsgs.foms.util.ConsoleInput;
import com.zsgs.foms.util.ParseHelper;

import java.util.List;
import java.util.Scanner;

public class AdminView {

    private final AdminModel adminModel;
    private final Scanner scanner;

    public AdminView() {
        this.adminModel = new AdminModel(this);
        this.scanner = ConsoleInput.getScanner();
    }

    public void addFoodItem() {
        FoodItem item = new FoodItem();
        System.out.print("Food name: ");
        item.setName(scanner.nextLine().trim());
        System.out.print("Category: ");
        item.setCategory(scanner.nextLine().trim());
        System.out.print("Price: ");
        Double price = ParseHelper.parsePositiveAmount(scanner.nextLine());
        System.out.print("Available quantity: ");
        Integer quantity = ParseHelper.parseNonNegativeInt(scanner.nextLine());
        if (price == null || quantity == null) {
            showMessage("Invalid price or quantity.");
            return;
        }
        item.setPrice(price);
        item.setAvailableQuantity(quantity);
        adminModel.addFoodItem(item);
    }

    public void updateFoodItem() {
        System.out.print("Enter food item ID: ");
        Integer id = ParseHelper.parsePositiveInt(scanner.nextLine());
        if (id == null) {
            showMessage("Invalid food item ID.");
            return;
        }
        FoodItem item = adminModel.getFoodItem(id.longValue());
        if (item == null) {
            showMessage("Food item not found.");
            return;
        }
        System.out.print("New name (" + item.getName() + "): ");
        String name = scanner.nextLine().trim();
        System.out.print("New category (" + item.getCategory() + "): ");
        String category = scanner.nextLine().trim();
        System.out.print("New price (" + item.getPrice() + "): ");
        String priceText = scanner.nextLine().trim();
        System.out.print("New quantity (" + item.getAvailableQuantity() + "): ");
        String quantityText = scanner.nextLine().trim();

        if (!name.isEmpty()) item.setName(name);
        if (!category.isEmpty()) item.setCategory(category);
        if (!priceText.isEmpty()) {
            Double price = ParseHelper.parsePositiveAmount(priceText);
            if (price == null) {
                showMessage("Invalid price.");
                return;
            }
            item.setPrice(price);
        }
        if (!quantityText.isEmpty()) {
            Integer quantity = ParseHelper.parseNonNegativeInt(quantityText);
            if (quantity == null) {
                showMessage("Invalid quantity.");
                return;
            }
            item.setAvailableQuantity(quantity);
        }
        adminModel.updateFoodItem(item);
    }

    public void updateOrderStatus() {
        System.out.print("Enter order numeric ID: ");
        Integer orderId = ParseHelper.parsePositiveInt(scanner.nextLine());
        if (orderId == null) {
            showMessage("Invalid order ID.");
            return;
        }
        Order order = adminModel.getOrder(orderId.longValue());
        if (order == null) {
            showMessage("Order not found.");
            return;
        }
        System.out.println("1. PLACED");
        System.out.println("2. PREPARING");
        System.out.println("3. OUT_FOR_DELIVERY");
        System.out.println("4. DELIVERED");
        System.out.println("5. CANCELLED");
        System.out.print("Choose status: ");
        String choice = scanner.nextLine().trim();
        Order.Status status;
        switch (choice) {
            case "1":
                status = Order.Status.PLACED;
                break;
            case "2":
                status = Order.Status.PREPARING;
                break;
            case "3":
                status = Order.Status.OUT_FOR_DELIVERY;
                break;
            case "4":
                status = Order.Status.DELIVERED;
                break;
            case "5":
                status = Order.Status.CANCELLED;
                break;
            default:
                showMessage("Invalid status.");
                return;
        }
        adminModel.updateOrderStatus(order, status);
    }

    public void showCustomers() {
        List<User> customers = adminModel.getCustomers();
        System.out.println();
        System.out.println("Customers");
        if (customers.isEmpty()) {
            System.out.println("No customers found.");
            return;
        }
        System.out.printf("%-5s %-10s %-25s %-25s %-12s%n", "ID", "Code", "Name", "Email", "Phone");
        for (User customer : customers) {
            System.out.printf("%-5d %-10s %-25s %-25s %-12s%n",
                    customer.getId(),
                    customer.getUserId(),
                    customer.getName(),
                    customer.getEmail(),
                    customer.getPhone());
        }
    }

    void showMessage(String message) {
        System.out.println(message);
    }
}
