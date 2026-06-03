package com.zsgs.foms.features.order;

import com.zsgs.foms.data.dto.Order;
import com.zsgs.foms.data.dto.OrderItem;
import com.zsgs.foms.data.dto.User;
import com.zsgs.foms.util.ParseHelper;

import java.util.List;

public class OrderView {

    private final OrderModel orderModel;
    private final User user;

    public OrderView(User user) {
        this.orderModel = new OrderModel(this);
        this.user = user;
    }

    public void placeOrder() {
        orderModel.placeOrder(user);
    }

    public void showMyOrders() {
        printOrders(orderModel.getOrders(user));
    }

    public void showAllOrders() {
        printOrders(orderModel.getOrders(user));
    }

    private void printOrders(List<Order> orders) {
        System.out.println();
        System.out.println("Orders");
        if (orders.isEmpty()) {
            System.out.println("No orders found.");
            return;
        }
        for (Order order : orders) {
            System.out.println("----------------------------------------");
            System.out.println("Order ID : " + order.getId());
            System.out.println("Order No : " + order.getOrderNo());
            System.out.println("Customer : " + order.getCustomerName());
            System.out.println("Address  : " + order.getDeliveryAddress());
            System.out.println("Status   : " + order.getStatus());
            System.out.println("Time     : " + ParseHelper.formatDateTime(order.getOrderedTime()));
            for (OrderItem item : order.getItems()) {
                System.out.println("  " + item.getItemName() + " x " + item.getQuantity()
                        + " = " + ParseHelper.formatMoney(item.getLineTotal()));
            }
            System.out.println("Total    : " + ParseHelper.formatMoney(order.getTotalAmount()));
        }
    }

    void showOrderPlaced(Order order) {
        System.out.println("Order placed successfully. Order no: " + order.getOrderNo());
        System.out.println("Total amount: " + ParseHelper.formatMoney(order.getTotalAmount()));
    }

    void showMessage(String message) {
        System.out.println(message);
    }
}
