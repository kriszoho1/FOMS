package com.zsgs.foms.features.cart;

import com.zsgs.foms.data.dto.CartItem;
import com.zsgs.foms.data.dto.FoodItem;
import com.zsgs.foms.data.dto.User;
import com.zsgs.foms.features.menu.MenuView;
import com.zsgs.foms.util.ConsoleInput;
import com.zsgs.foms.util.ParseHelper;

import java.util.List;
import java.util.Scanner;

public class CartView {

    private final CartModel cartModel;
    private final User user;
    private final Scanner scanner;

    public CartView(User user) {
        this.cartModel = new CartModel(this);
        this.user = user;
        this.scanner = ConsoleInput.getScanner();
    }

    public void addItem() {
        new MenuView(user).showMenu();
        System.out.print("Enter food item ID: ");
        Integer foodId = ParseHelper.parsePositiveInt(scanner.nextLine());
        System.out.print("Enter quantity: ");
        Integer quantity = ParseHelper.parsePositiveInt(scanner.nextLine());
        if (foodId == null || quantity == null) {
            showMessage("Invalid item id or quantity.");
            return;
        }
        cartModel.addItem(user, foodId.longValue(), quantity);
    }

    public void showCart() {
        List<CartItem> cart = cartModel.getCart(user);
        System.out.println();
        System.out.println("My Cart");
        if (cart.isEmpty()) {
            System.out.println("Your cart is empty.");
            return;
        }
        double total = 0.0;
        System.out.printf("%-5s %-25s %-8s %-12s %-12s%n", "ID", "Item", "Qty", "Price", "Total");
        for (CartItem cartItem : cart) {
            FoodItem item = cartModel.getFoodItem(cartItem.getFoodItemId());
            if (item == null) continue;
            double lineTotal = item.getPrice() * cartItem.getQuantity();
            total += lineTotal;
            System.out.printf("%-5d %-25s %-8d %-12s %-12s%n",
                    item.getId(),
                    item.getName(),
                    cartItem.getQuantity(),
                    ParseHelper.formatMoney(item.getPrice()),
                    ParseHelper.formatMoney(lineTotal));
        }
        System.out.println("Cart total: " + ParseHelper.formatMoney(total));
    }

    void showMessage(String message) {
        System.out.println(message);
    }
}
