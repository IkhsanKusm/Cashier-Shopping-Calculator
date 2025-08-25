import java.util.ArrayList;
import java.util.Scanner;

class Item {
    private String name;
    private double price;
    private int quantity;

    public Item(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getSubtotal() {
        return price * quantity;
    }
}

public class ShoppingCalculator {
    private ArrayList<Item> shoppingList = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    public void addItem() {
        System.out.println("\n=== ADD ITEM ===");
        System.out.print("Item name: ");
        String name = scanner.nextLine();

        double price = 0;
        int quantity = 0;
        boolean validInput = false;

        while (!validInput) {
            try {
                System.out.print("Price: ");
                price = Double.parseDouble(scanner.nextLine());
                System.out.print("Quantity: ");
                quantity = Integer.parseInt(scanner.nextLine());

                if (price < 0 || quantity < 0) {
                    System.out.println("Error: Price and quantity cannot be negative. Please try again.");
                } else {
                    validInput = true;
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Invalid input. Please enter a valid number for price and quantity.");
            }
        }

        Item newItem = new Item(name, price, quantity);
        shoppingList.add(newItem);
        System.out.println("Item successfully added!");
    }

    public void displayShoppingList() {
        if (shoppingList.isEmpty()) {
            System.out.println("\nShopping list is empty. Please add some items first.");
            return;
        }

        System.out.println("\n=== SHOPPING LIST ===");
        System.out.printf("%-4s | %-15s | %-10s | %-5s | %s\n", "No.", "Item Name", "Price", "Qty", "Subtotal");
        System.out.println("-----------------------------------------------------");

        for (int i = 0; i < shoppingList.size(); i++) {
            Item item = shoppingList.get(i);
            System.out.printf("%-4d | %-15s | %-10.2f | %-5d | %.2f\n",
                    i + 1,
                    item.getName(),
                    item.getPrice(),
                    item.getQuantity(),
                    item.getSubtotal());
        }
    }

    public void calculateTotal() {
        if (shoppingList.isEmpty()) {
            System.out.println("\nShopping list is empty. Please add some items first.");
            return;
        }

        System.out.println("\n=== CALCULATE TOTAL ===");
        double subtotal = 0;
        for (Item item : shoppingList) {
            subtotal += item.getSubtotal();
        }

        double discount = 0;
        double totalPayment = subtotal;

        if (subtotal >= 500000) {
            discount = subtotal * 0.10;
            totalPayment = subtotal - discount;
            System.out.printf("Discount (10%%): %.2f\n", discount);
        } else if (subtotal >= 200000) {
            discount = subtotal * 0.05;
            totalPayment = subtotal - discount;
            System.out.printf("Discount (5%%): %.2f\n", discount);
        }

        System.out.printf("Subtotal: %.2f\n", subtotal);
        System.out.printf("Total Payment: %.2f\n", totalPayment);
    }
}