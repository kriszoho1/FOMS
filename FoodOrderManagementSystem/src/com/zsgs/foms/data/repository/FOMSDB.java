package com.zsgs.foms.data.repository;

import com.zsgs.foms.data.dto.CartItem;
import com.zsgs.foms.data.dto.FoodItem;
import com.zsgs.foms.data.dto.Invoice;
import com.zsgs.foms.data.dto.Order;
import com.zsgs.foms.data.dto.User;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class FOMSDB {

    private static FOMSDB fomsDB;

    private final List<User> users = new ArrayList<>();
    private final List<FoodItem> foodItems = new ArrayList<>();
    private final List<Order> orders = new ArrayList<>();
    private final List<Invoice> invoices = new ArrayList<>();
    private final Map<Long, List<CartItem>> carts = new HashMap<>();
    private long userPk = 0L;
    private long foodItemPk = 0L;
    private long orderPk = 0L;
    private long invoicePk = 0L;

    private FOMSDB() {
        seedData();
    }

    public static FOMSDB getInstance() {
        if (fomsDB == null) {
            fomsDB = new FOMSDB();
        }
        return fomsDB;
    }

    private void seedData() {
        User admin = new User();
        admin.setName("Admin");
        admin.setEmail("admin@foms.com");
        admin.setPassword("admin123");
        admin.setPhone("9999999999");
        admin.setAddress("FOMS Kitchen");
        admin.setRole(User.Role.ADMIN);
        addUser(admin);

        addFood("Veg Burger", "Snacks", 90.0, 25);
        addFood("Paneer Fried Rice", "Main Course", 160.0, 20);
        addFood("Masala Dosa", "Breakfast", 75.0, 30);
        addFood("Chocolate Milkshake", "Beverages", 110.0, 18);
    }

    public User addUser(User user) {
        if (user == null || isBlank(user.getEmail())) return null;
        userPk++;
        user.setId(userPk);
        user.setUserId(String.format(Locale.ROOT, "USR%05d", userPk));
        if (user.getCreatedTime() == null) user.setCreatedTime(System.currentTimeMillis());
        if (user.getRole() == null) user.setRole(User.Role.CUSTOMER);
        users.add(user);
        return user;
    }

    public User getUserByEmail(String email) {
        if (isBlank(email)) return null;
        String key = email.trim().toLowerCase(Locale.ROOT);
        for (User user : users) {
            if (user.getEmail() != null && user.getEmail().trim().toLowerCase(Locale.ROOT).equals(key)) {
                return user;
            }
        }
        return null;
    }

    public User authenticate(String email, String password) {
        User user = getUserByEmail(email);
        if (user == null || password == null) return null;
        return password.equals(user.getPassword()) ? user : null;
    }

    public List<User> getCustomers() {
        List<User> result = new ArrayList<>();
        for (User user : users) {
            if (user.getRole() == User.Role.CUSTOMER) result.add(user);
        }
        return result;
    }

    public FoodItem addFood(String name, String category, double price, int quantity) {
        FoodItem item = new FoodItem();
        item.setName(name);
        item.setCategory(category);
        item.setPrice(price);
        item.setAvailableQuantity(quantity);
        item.setAvailable(quantity > 0);
        return addFoodItem(item);
    }

    public FoodItem addFoodItem(FoodItem item) {
        if (item == null || isBlank(item.getName())) return null;
        foodItemPk++;
        item.setId(foodItemPk);
        item.setItemCode(String.format(Locale.ROOT, "FOOD%04d", foodItemPk));
        item.setAvailable(item.getAvailableQuantity() > 0);
        foodItems.add(item);
        return item;
    }

    public FoodItem getFoodItemById(Long id) {
        if (id == null) return null;
        for (FoodItem item : foodItems) {
            if (id.equals(item.getId())) return item;
        }
        return null;
    }

    public List<FoodItem> getFoodItems() {
        return new ArrayList<>(foodItems);
    }

    public List<FoodItem> getAvailableFoodItems() {
        List<FoodItem> result = new ArrayList<>();
        for (FoodItem item : foodItems) {
            if (item.isAvailable() && item.getAvailableQuantity() > 0) result.add(item);
        }
        return result;
    }

    public List<CartItem> getCart(Long customerId) {
        if (customerId == null) return new ArrayList<>();
        List<CartItem> cart = carts.get(customerId);
        if (cart == null) return new ArrayList<>();
        return cart;
    }

    public void addToCart(Long customerId, Long foodItemId, int quantity) {
        List<CartItem> cart = carts.computeIfAbsent(customerId, key -> new ArrayList<>());
        for (CartItem item : cart) {
            if (foodItemId.equals(item.getFoodItemId())) {
                item.setQuantity(item.getQuantity() + quantity);
                return;
            }
        }
        cart.add(new CartItem(foodItemId, quantity));
    }

    public void clearCart(Long customerId) {
        if (customerId != null) carts.remove(customerId);
    }

    public Order addOrder(Order order) {
        if (order == null) return null;
        orderPk++;
        order.setId(orderPk);
        order.setOrderNo(String.format(Locale.ROOT, "ORD%05d", orderPk));
        if (order.getStatus() == null) order.setStatus(Order.Status.PLACED);
        if (order.getOrderedTime() == null) order.setOrderedTime(System.currentTimeMillis());
        orders.add(order);
        return order;
    }

    public List<Order> getOrders() {
        return new ArrayList<>(orders);
    }

    public List<Order> getOrdersByCustomer(Long customerId) {
        List<Order> result = new ArrayList<>();
        for (Order order : orders) {
            if (customerId != null && customerId.equals(order.getCustomerId())) result.add(order);
        }
        return result;
    }

    public Order getOrderById(Long id) {
        if (id == null) return null;
        for (Order order : orders) {
            if (id.equals(order.getId())) return order;
        }
        return null;
    }

    public Invoice addInvoice(Order order) {
        if (order == null) return null;
        invoicePk++;
        Invoice invoice = new Invoice();
        invoice.setId(invoicePk);
        invoice.setInvoiceNo(String.format(Locale.ROOT, "INV%05d", invoicePk));
        invoice.setOrderId(order.getId());
        invoice.setTotalAmount(order.getTotalAmount());
        invoice.setGeneratedTime(System.currentTimeMillis());
        invoices.add(invoice);
        return invoice;
    }

    public Invoice getInvoiceByOrderId(Long orderId) {
        if (orderId == null) return null;
        for (Invoice invoice : invoices) {
            if (orderId.equals(invoice.getOrderId())) return invoice;
        }
        return null;
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
