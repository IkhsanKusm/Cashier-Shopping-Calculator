# Cashier Shopping Calculator

This is a simple, console-based Java application that acts as a shopping calculator for a cashier. It allows you to add items with their price and quantity, display a list of all items, and calculate the final total, including applicable discounts.

---

## Features

* **Add Items**: Add new items to the shopping list by providing a name, price, and quantity.
* **Input Validation**: Ensures that price and quantity cannot be negative numbers.
* **Display List**: Shows a formatted table of all items in the list, including the item number, name, price, quantity, and subtotal for each item.
* **Calculate Total**: Calculates the final bill.
    * Shows the total subtotal (before discounts).
    * Applies a 10% discount if the subtotal is 500,000 or more.
    * Applies a 5% discount if the subtotal is 200,000 or more (but less than 500,000).
    * Displays the final total payment after discounts.

---

## How to Use

1.  **Compile the Java files:**
    ```bash
    javac src/Item.java src/ShoppingCalculator.java src/Main.java
    ```
    *(Note: Since `Item` is an inner class in `ShoppingCalculator.java`, you might just need to compile the main files)*
    ```bash
    javac src/ShoppingCalculator.java src/Main.java
    ```

2.  **Run the application:**
    ```bash
    java -cp src Main
    ```

3.  **Use the menu:**
    Once running, you will see a menu:
    ```
    ===== SHOPPING CALCULATOR =====
    1. Add Item
    2. Display Shopping List
    3. Calculate Total
    4. Exit
    Choose menu:
    ```
    * Choose `1` to add an item.
    * Choose `2` to see the current list.
    * Choose `3` to calculate the final price with discounts.
    * Choose `4` to exit the program.
