package com.zsgs.foms.features.home;

import com.zsgs.foms.data.dto.User;
import com.zsgs.foms.features.admin.AdminView;
import com.zsgs.foms.features.cart.CartView;
import com.zsgs.foms.features.invoice.InvoiceView;
import com.zsgs.foms.features.menu.MenuView;
import com.zsgs.foms.features.order.OrderView;
import com.zsgs.foms.util.ConsoleInput;

import java.util.Scanner;

public class HomeView {

    private final HomeModel homeModel;
    private final User user;
    private final Scanner scanner;

    public HomeView(User user) {
        this.homeModel = new HomeModel(this);
        this.user = user;
        this.scanner = ConsoleInput.getScanner();
    }

    public void init() {
        homeModel.init(user);
    }

    void showAdminMenu() {
        while (true) {
            System.out.println();
            System.out.println("Admin Home");
            System.out.println("1. View food menu");
            System.out.println("2. Add food item");
            System.out.println("3. Update food item");
            System.out.println("4. View all orders");
            System.out.println("5. Update order status");
            System.out.println("6. View customers");
            System.out.println("7. Sign out");
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    new MenuView(user).showMenu();
                    break;
                case "2":
                    new AdminView().addFoodItem();
                    break;
                case "3":
                    new AdminView().updateFoodItem();
                    break;
                case "4":
                    new OrderView(user).showAllOrders();
                    break;
                case "5":
                    new AdminView().updateOrderStatus();
                    break;
                case "6":
                    new AdminView().showCustomers();
                    break;
                case "7":
                    System.out.println("You have been signed out.");
                    return;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    void showCustomerMenu() {
        while (true) {
            System.out.println();
            System.out.println("Customer Home");
            System.out.println("1. View food menu");
            System.out.println("2. Add item to cart");
            System.out.println("3. View cart");
            System.out.println("4. Place order");
            System.out.println("5. My orders");
            System.out.println("6. View invoice");
            System.out.println("7. Sign out");
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    new MenuView(user).showMenu();
                    break;
                case "2":
                    new CartView(user).addItem();
                    break;
                case "3":
                    new CartView(user).showCart();
                    break;
                case "4":
                    new OrderView(user).placeOrder();
                    break;
                case "5":
                    new OrderView(user).showMyOrders();
                    break;
                case "6":
                    new InvoiceView(user).showInvoice();
                    break;
                case "7":
                    System.out.println("You have been signed out.");
                    return;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }
}
