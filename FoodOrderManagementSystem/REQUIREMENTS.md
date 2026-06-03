# Food Order Management System - Requirements Document

## 1. Project Overview

The Food Order Management System (FOMS) is a console-based Java application that allows customers to sign up, sign in, browse food items, manage a cart, place food orders, and view invoices. It also provides admin features for managing food items, viewing customers, viewing orders, and updating order statuses.

The application is intended for a small food ordering environment where the system runs locally and stores data in memory during execution.

## 2. Objectives

- Provide a simple food ordering workflow for customers.
- Allow administrators to manage the food menu and customer orders.
- Maintain order, cart, invoice, user, and food item information during application runtime.
- Generate invoices automatically after successful order placement.
- Validate user input for important numeric fields such as price, quantity, food item ID, and order ID.

## 3. Scope

### In Scope

- Customer registration and login.
- Admin login using seeded admin credentials.
- Food item listing for customers and admins.
- Food item creation and update by admin.
- Customer cart management.
- Order placement from cart.
- Order status management by admin.
- Invoice generation and viewing.
- Viewing registered customers.

### Out of Scope

- Online payment processing.
- Persistent database storage.
- Delivery partner management.
- Email or SMS notifications.
- Password encryption.
- Multi-restaurant support.

## 4. Users and Roles

### Admin

The admin is responsible for managing food items and orders.

Admin capabilities:

- Sign in with admin credentials.
- View the complete food menu.
- Add new food items.
- Update existing food item details.
- View all customer orders.
- Update order status.
- View registered customers.
- Sign out.

Default admin credentials:

- Email: `admin@foms.com`
- Password: `admin123`

### Customer

The customer uses the system to order food.

Customer capabilities:

- Create a new account.
- Sign in using email and password.
- View available food items.
- Add available food items to cart.
- View cart details and total amount.
- Place an order from the cart.
- View personal order history.
- View invoice for own orders.
- Sign out.

## 5. Functional Requirements

### 5.1 Landing Menu

- The system shall display a welcome message and application version.
- The system shall provide options to sign up, sign in, or exit.
- The system shall show an error message for invalid menu options.

### 5.2 Customer Sign Up

- The system shall collect customer name, email, password, phone, and address.
- The system shall create a customer account when the email is not already registered.
- The system shall assign a unique customer code in the format `USR00001`.
- The system shall reject duplicate email registrations.
- The system shall show a success message after account creation.

### 5.3 Sign In

- The system shall authenticate users using email and password.
- The system shall route admin users to the admin menu.
- The system shall route customer users to the customer menu.
- The system shall show an error message for invalid credentials.

### 5.4 Food Menu

- The system shall display food item ID, item code, name, category, price, quantity, and status.
- The admin shall be able to view all food items.
- The customer shall only see available food items.
- Food prices shall be displayed in rupee format.

### 5.5 Admin Food Item Management

- The admin shall be able to add a food item with name, category, price, and available quantity.
- The system shall assign a unique food item code in the format `FOOD0001`.
- The system shall reject invalid price or quantity values.
- The admin shall be able to update food item name, category, price, and quantity.
- The system shall mark a food item as unavailable when its quantity is zero.
- The system shall mark a food item as available when its quantity is greater than zero.

### 5.6 Cart Management

- The customer shall be able to add a food item to the cart by entering food item ID and quantity.
- The system shall reject invalid food item IDs and invalid quantities.
- The system shall reject unavailable food items.
- The system shall reject cart additions when requested quantity is greater than available stock.
- If the same food item is added again, the system shall increase the existing cart quantity.
- The customer shall be able to view cart items with item name, quantity, price, line total, and cart total.
- The system shall show a message when the cart is empty.

### 5.7 Order Management

- The customer shall be able to place an order from the cart.
- The system shall reject order placement when the cart is empty.
- The system shall verify item availability and quantity before placing an order.
- The system shall reduce food item stock after successful order placement.
- The system shall clear the customer's cart after successful order placement.
- The system shall assign a unique order number in the format `ORD00001`.
- The default order status shall be `PLACED`.
- Customers shall be able to view only their own orders.
- Admin shall be able to view all orders.

Supported order statuses:

- `PLACED`
- `PREPARING`
- `OUT_FOR_DELIVERY`
- `DELIVERED`
- `CANCELLED`

### 5.8 Admin Order Status Update

- The admin shall be able to update an order status using the order numeric ID.
- The system shall reject invalid order IDs.
- The system shall reject invalid status choices.
- The system shall show a confirmation message after status update.

### 5.9 Invoice Management

- The system shall automatically generate an invoice after successful order placement.
- The system shall assign a unique invoice number in the format `INV00001`.
- The customer shall be able to view invoices only for their own orders.
- The admin shall be able to access invoices for any order.
- The invoice shall display invoice number, order number, customer name, generated time, ordered items, unit price, line total, and grand total.

### 5.10 Customer Management

- The admin shall be able to view all registered customers.
- The customer list shall display customer ID, customer code, name, email, and phone number.
- The system shall show a message when no customers are registered.

## 6. Data Requirements

### User

- Numeric ID
- User code
- Name
- Email
- Password
- Phone
- Address
- Role
- Created time

### Food Item

- Numeric ID
- Item code
- Name
- Category
- Price
- Available quantity
- Availability status

### Cart Item

- Food item ID
- Quantity

### Order

- Numeric ID
- Order number
- Customer ID
- Customer name
- Delivery address
- Ordered items
- Total amount
- Status
- Ordered time

### Order Item

- Food item ID
- Item name
- Unit price
- Quantity
- Line total

### Invoice

- Numeric ID
- Invoice number
- Order ID
- Total amount
- Generated time

## 7. Validation Requirements

- Email shall not be duplicated during customer sign up.
- Food item price shall be a positive amount.
- Food item quantity shall be a non-negative integer.
- Food item ID shall be a positive integer.
- Order ID shall be a positive integer.
- Cart quantity shall be a positive integer.
- Order quantity shall not exceed available food item quantity.
- Invalid menu choices shall display an error message and allow the user to continue.

## 8. Non-Functional Requirements

### Usability

- The system shall use clear console menus.
- The system shall display meaningful success and error messages.
- The system shall format money values consistently.
- The system shall format date and time values consistently.

### Reliability

- The system shall prevent ordering unavailable items.
- The system shall prevent ordering quantities greater than available stock.
- The system shall keep customer order access restricted to the owning customer.

### Maintainability

- The code shall follow a feature-based package structure.
- The system shall separate view classes, model classes, DTO classes, repository classes, and utility classes.
- Common console input and parsing logic shall be handled through utility classes.

### Performance

- The system shall respond immediately for small in-memory data sets.
- The system shall use simple collection-based storage during runtime.

### Security

- The system shall require sign in before accessing admin or customer home menus.
- Admin features shall be available only to users with the admin role.
- Customer invoice access shall be limited to the customer who owns the order.

## 9. System Constraints

- The application is console-based.
- The application stores data in memory using a singleton repository.
- All data is lost when the application stops.
- The application is built using core Java.
- No external database or third-party framework is required.

## 10. Assumptions

- The system is used by one user at a time in a console session.
- The seeded admin account is sufficient for administration.
- Food item stock is managed manually by the admin.
- Payment is handled outside the system.
- Delivery address is taken from the customer's registered address.

## 11. Future Enhancements

- Add persistent database storage.
- Add password hashing.
- Add customer profile update.
- Add remove item from cart and update cart quantity features.
- Add payment status tracking.
- Add search and filter options for food items.
- Add order cancellation by customer.
- Add sales reports for admin.
