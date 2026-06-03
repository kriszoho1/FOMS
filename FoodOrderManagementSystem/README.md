# Food Order Management System

Console-based Java project following the same simple package style as `ThiranX_V1_0_0`.

## Default Admin Login

- Email: `admin@foms.com`
- Password: `admin123`

## Main Features

- Customer sign up and sign in
- Admin sign in
- Food menu listing
- Add and update food items
- Add food items to customer cart
- Place orders from cart
- View customer orders and all admin orders
- Update order status
- Generate and view invoices
- View registered customers

## Run

From this folder:

```powershell
javac -d out (Get-ChildItem -Recurse -Filter *.java src | ForEach-Object { $_.FullName })
java -cp out com.zsgs.foms.FoodOrderManagementSystemApplication
```
