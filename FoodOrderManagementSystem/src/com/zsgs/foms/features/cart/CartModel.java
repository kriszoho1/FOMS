package com.zsgs.foms.features.cart;

import com.zsgs.foms.data.dto.CartItem;
import com.zsgs.foms.data.dto.FoodItem;
import com.zsgs.foms.data.dto.User;
import com.zsgs.foms.data.repository.FOMSDB;

import java.util.List;

class CartModel {

    private final CartView cartView;
    private final FOMSDB db = FOMSDB.getInstance();

    CartModel(CartView cartView) {
        this.cartView = cartView;
    }

    List<CartItem> getCart(User user) {
        return db.getCart(user.getId());
    }

    FoodItem getFoodItem(Long foodItemId) {
        return db.getFoodItemById(foodItemId);
    }

    void addItem(User user, Long foodItemId, int quantity) {
        FoodItem item = db.getFoodItemById(foodItemId);
        if (item == null || !item.isAvailable()) {
            cartView.showMessage("Food item not found or not available.");
            return;
        }
        if (quantity > item.getAvailableQuantity()) {
            cartView.showMessage("Only " + item.getAvailableQuantity() + " quantity available.");
            return;
        }
        db.addToCart(user.getId(), foodItemId, quantity);
        cartView.showMessage("Item added to cart.");
    }
}
