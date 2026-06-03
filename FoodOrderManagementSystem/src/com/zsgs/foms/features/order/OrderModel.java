package com.zsgs.foms.features.order;

import com.zsgs.foms.data.dto.CartItem;
import com.zsgs.foms.data.dto.FoodItem;
import com.zsgs.foms.data.dto.Order;
import com.zsgs.foms.data.dto.OrderItem;
import com.zsgs.foms.data.dto.User;
import com.zsgs.foms.data.repository.FOMSDB;

import java.util.ArrayList;
import java.util.List;

class OrderModel {

    private final OrderView orderView;
    private final FOMSDB db = FOMSDB.getInstance();

    OrderModel(OrderView orderView) {
        this.orderView = orderView;
    }

    List<Order> getOrders(User user) {
        if (user.getRole() == User.Role.ADMIN) return db.getOrders();
        return db.getOrdersByCustomer(user.getId());
    }

    void placeOrder(User user) {
        List<CartItem> cart = db.getCart(user.getId());
        if (cart.isEmpty()) {
            orderView.showMessage("Your cart is empty.");
            return;
        }

        List<OrderItem> orderItems = new ArrayList<>();
        double total = 0.0;
        for (CartItem cartItem : cart) {
            FoodItem foodItem = db.getFoodItemById(cartItem.getFoodItemId());
            if (foodItem == null || !foodItem.isAvailable()) {
                orderView.showMessage("Some cart items are no longer available.");
                return;
            }
            if (cartItem.getQuantity() > foodItem.getAvailableQuantity()) {
                orderView.showMessage(foodItem.getName() + " has only " + foodItem.getAvailableQuantity() + " left.");
                return;
            }
            OrderItem orderItem = new OrderItem();
            orderItem.setFoodItemId(foodItem.getId());
            orderItem.setItemName(foodItem.getName());
            orderItem.setUnitPrice(foodItem.getPrice());
            orderItem.setQuantity(cartItem.getQuantity());
            total += orderItem.getLineTotal();
            orderItems.add(orderItem);
        }

        for (CartItem cartItem : cart) {
            FoodItem foodItem = db.getFoodItemById(cartItem.getFoodItemId());
            foodItem.setAvailableQuantity(foodItem.getAvailableQuantity() - cartItem.getQuantity());
            foodItem.setAvailable(foodItem.getAvailableQuantity() > 0);
        }

        Order order = new Order();
        order.setCustomerId(user.getId());
        order.setCustomerName(user.getName());
        order.setDeliveryAddress(user.getAddress());
        order.setItems(orderItems);
        order.setTotalAmount(total);
        db.addOrder(order);
        db.addInvoice(order);
        db.clearCart(user.getId());
        orderView.showOrderPlaced(order);
    }
}
