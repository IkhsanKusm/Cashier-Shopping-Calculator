import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ShoppingCalculator calculator = new ShoppingCalculator();
        int choice;

        do {
            System.out.println("\n===== SHOPPING CALCULATOR =====");
            System.out.println("1. Add Item");
            System.out.println("2. Display Shopping List");
            System.out.println("3. Calculate Total");
            System.out.println("4. Exit");
            System.out.print("Choose menu: ");

            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                choice = -1; // Menandakan input tidak valid
            }

            switch (choice) {
                case 1:
                    calculator.addItem();
                    break;
                case 2:
                    calculator.displayShoppingList();
                    break;
                case 3:
                    calculator.calculateTotal();
                    break;
                case 4:
                    System.out.println("Thank you for using the Shopping Calculator. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please choose a menu from 1 to 4.");
                    break;
            }

            if (choice != 4) {
                System.out.print("\nPress Enter to continue...");
                scanner.nextLine();
            }

        } while (choice != 4);
    }
}