package com.zsgs.foms.features.admin;

import com.zsgs.foms.data.dto.FoodItem;
import com.zsgs.foms.data.dto.Order;
import com.zsgs.foms.data.dto.User;
import com.zsgs.foms.data.repository.FOMSDB;

import java.util.List;

class AdminModel {

    private final AdminView adminView;
    private final FOMSDB db = FOMSDB.getInstance();

    AdminModel(AdminView adminView) {
        this.adminView = adminView;
    }

    void addFoodItem(FoodItem item) {
        FoodItem created = db.addFoodItem(item);
        if (created == null) {
            adminView.showMessage("Unable to add food item.");
            return;
        }
        adminView.showMessage("Food item added with code " + created.getItemCode() + ".");
    }

    FoodItem getFoodItem(Long id) {
        return db.getFoodItemById(id);
    }

    void updateFoodItem(FoodItem item) {
        if (item == null) {
            adminView.showMessage("Food item not found.");
            return;
        }
        item.setAvailable(item.getAvailableQuantity() > 0);
        adminView.showMessage("Food item updated.");
    }

    List<User> getCustomers() {
        return db.getCustomers();
    }

    Order getOrder(Long id) {
        return db.getOrderById(id);
    }

    void updateOrderStatus(Order order, Order.Status status) {
        if (order == null || status == null) {
            adminView.showMessage("Invalid order or status.");
            return;
        }
        order.setStatus(status);
        adminView.showMessage("Order status updated to " + status + ".");
    }
}
