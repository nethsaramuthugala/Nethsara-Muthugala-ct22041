import java.util.Scanner;

public class MyJavaBurgers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double grandTotal = 0.0;
        String orderSummary = String.format("%-15s %-10s %-10s %-10s\n", "Item", "Price", "Qty", "Subtotal");
        orderSummary += "--------------------------------------------------\n";

        boolean isOrdering = true;

        System.out.println("Welcome to MyJava Burgers!");

        while (isOrdering) {
            System.out.println("\n--- Main Menu ---");
            System.out.println("1. Entree");
            System.out.println("2. Side Dish");
            System.out.println("3. Drink");
            System.out.println("4. Finish Order & Checkout");
            System.out.print("Select a category (1-4): ");

            int category = scanner.nextInt();

            if (category == 4) {
                isOrdering = false;
                continue;
            }

            int itemID = 0;
            int quantity = 0;
            double price = 0.0;
            String itemName = "";

            // Handle Category Selection
            switch (category) {
                case 1: // Entree
                    System.out.println("\n--- Entrees ---");
                    System.out.println("1. Tofu Burger ($3.49)");
                    System.out.println("2. Cajun Chicken ($4.59)");
                    System.out.println("3. Buffalo Wings ($3.99)");
                    System.out.println("4. Rainbow Fillet ($2.99)");
                    System.out.print("Enter Item ID: ");
                    itemID = scanner.nextInt();

                    switch (itemID) {
                        case 1: itemName = "Tofu Burger"; price = 3.49; break;
                        case 2: itemName = "Cajun Chicken"; price = 4.59; break;
                        case 3: itemName = "Buffalo Wings"; price = 3.99; break;
                        case 4: itemName = "Rainbow Fillet"; price = 2.99; break;
                        default: System.out.println("Invalid item ID."); continue;
                    }
                    break;

                case 2: // Side Dish
                    System.out.println("\n--- Side Dishes ---");
                    System.out.println("1. Rice Cracker ($0.79)");
                    System.out.println("2. No-Salt Fries ($0.69)");
                    System.out.println("3. Zucchini ($1.09)");
                    System.out.println("4. Brown Rice ($0.59)");
                    System.out.print("Enter Item ID: ");
                    itemID = scanner.nextInt();

                    switch (itemID) {
                        case 1: itemName = "Rice Cracker"; price = 0.79; break;
                        case 2: itemName = "No-Salt Fries"; price = 0.69; break;
                        case 3: itemName = "Zucchini"; price = 1.09; break;
                        case 4: itemName = "Brown Rice"; price = 0.59; break;
                        default: System.out.println("Invalid item ID."); continue;
                    }
                    break;

                case 3: // Drink
                    System.out.println("\n--- Drinks ---");
                    System.out.println("1. Cafe Mocha ($1.99)");
                    System.out.println("2. Cafe Latte ($1.90)");
                    System.out.println("3. Espresso ($2.49)");
                    System.out.println("4. Oolong Tea ($0.99)");
                    System.out.print("Enter Item ID: ");
                    itemID = scanner.nextInt();

                    switch (itemID) {
                        case 1: itemName = "Cafe Mocha"; price = 1.99; break;
                        case 2: itemName = "Cafe Latte"; price = 1.90; break;
                        case 3: itemName = "Espresso"; price = 2.49; break;
                        case 4: itemName = "Oolong Tea"; price = 0.99; break;
                        default: System.out.println("Invalid item ID."); continue;
                    }
                    break;

                default:
                    System.out.println("Invalid category selected.");
                    continue; // Skip the rest of the loop and start over
            }

            // Get Quantity and Calculate Subtotal
            System.out.print("Enter quantity for " + itemName + ": ");
            quantity = scanner.nextInt();

            if (quantity > 0) {
                double subtotal = price * quantity;
                grandTotal += subtotal;

                // Add to order summary string
                orderSummary += String.format("%-15s $%-9.2f %-10d $%-10.2f\n",
                        itemName, price, quantity, subtotal);
                System.out.println("Added to order!");
            } else {
                System.out.println("Quantity must be greater than 0.");
            }
        }

        // Print Final Receipt
        System.out.println("\n==================================================");
        System.out.println(orderSummary);
        System.out.println("==================================================");
        System.out.printf("OVERALL TOTAL: $%.2f\n", grandTotal);
        System.out.println("Thank you for dining at MyJava Burgers!");

        scanner.close();
    }
}