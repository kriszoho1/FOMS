package com.zsgs.foms.features.menu;

import com.zsgs.foms.data.dto.FoodItem;
import com.zsgs.foms.data.dto.User;
import com.zsgs.foms.util.ParseHelper;

import java.util.List;

public class MenuView {

    private final MenuModel menuModel;
    private final User user;

    public MenuView(User user) {
        this.menuModel = new MenuModel();
        this.user = user;
    }

    public void showMenu() {
        List<FoodItem> items = menuModel.getMenuItems();
        System.out.println();
        System.out.println("Food Menu");
        if (items.isEmpty()) {
            System.out.println("No food items available.");
            return;
        }
        System.out.printf("%-5s %-10s %-25s %-15s %-12s %-8s %-10s%n",
                "ID", "Code", "Name", "Category", "Price", "Qty", "Status");
        for (FoodItem item : items) {
            if (user.getRole() == User.Role.CUSTOMER && !item.isAvailable()) continue;
            System.out.printf("%-5d %-10s %-25s %-15s %-12s %-8d %-10s%n",
                    item.getId(),
                    item.getItemCode(),
                    item.getName(),
                    item.getCategory(),
                    ParseHelper.formatMoney(item.getPrice()),
                    item.getAvailableQuantity(),
                    item.isAvailable() ? "Available" : "Hidden");
        }
    }
}
