import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main { // This class handles all of the main functions of an online store.
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double balance = 250.00; // The customer's starting balance.
        double cost; // The total cost of the items in the cart. This gets updated after each loop.

        // Creates items to be sold.
        Item tshirt = new Item("T-Shirt", 19.99);
        Item chair = new Item("Chair", 74.99);
        Item sunglasses = new Item("Sunglasses", 14.99);
        Item hat = new Item("Hat", 24.99);
        Item shoes = new Item("Shoes", 59.99);
        Item backpack = new Item("Backpack", 44.99);
        Item watch = new Item("Watch", 49.99);
        Item socks = new Item("Socks", 9.99);
        Item waterbottle = new Item("Water Bottle", 19.99);
        Item wallet = new Item("Wallet", 29.99);

        ArrayList<Item> store = new ArrayList<>(List.of(
                tshirt, chair, sunglasses, hat, shoes, backpack, watch, socks, waterbottle, wallet
        )); // Adds the items we created to the list of items to be purchased.
        ArrayList<Item> cart = new ArrayList<>(); // Creates a shopping cart that stores items you want to purchase.

        while (true) { // Main shopping loop.
            cost = 0.00;
            for (int i = 0; i < cart.size(); i++) {
                cost += cart.get(i).getBasePrice(); // Calculates total cost of items in your cart.
            }

            System.out.printf("%nBalance: $%.2f | Items in Cart: %d | Total Cost: $%.2f%n",
                    balance, cart.size(), cost); // Prints balance, items in cart, and total cost.

            System.out.print("Continue Shopping? (yes/no): ");
            String continueChoice = input.nextLine().trim();

            if (continueChoice.equalsIgnoreCase("no") || continueChoice.equalsIgnoreCase("n")) { // Determines if the shopping loop continues.
                System.out.print("Checkout? (yes/no): ");
                String checkoutChoice = input.nextLine().trim();

                if (checkoutChoice.equalsIgnoreCase("no") || checkoutChoice.equalsIgnoreCase("n")) { // Cancels the shopping order.
                    System.out.println("Sorry we didn't have what you were looking for.");
                    break;
                } else {
                    if (cost > balance) { // Tried checking out without enough money.
                        System.out.println("Your total cost is more than your current balance.");
                    } else { // Final checkout
                        System.out.println("\n--- Receipt ---");
                        for (Item item : cart) {
                            System.out.printf("- %s: $%.2f%n", item.getName(), item.getBasePrice());
                        }
                        System.out.printf("Items in Cart: %d | Total Cost: $%.2f%n", cart.size(), cost);
                        System.out.printf("Leftover Balance: $%.2f%n", (balance - cost));
                        break;
                    }
                }
            } else {
                System.out.println("\n--- Available Items ---");
                for (int i = 0; i < store.size(); i++) {
                    Item current = store.get(i);
                    System.out.printf("%d. %s - $%.2f%n", i + 1, current.getName(), current.getBasePrice());
                }

                System.out.print("Enter item number to add to cart (or 0 to skip): ");
                String rawSelection = input.nextLine().trim();

                try {
                    int selection = Integer.parseInt(rawSelection);
                    if (selection == 0) {
                        System.out.println("No item added.");
                    } else if (selection >= 1 && selection <= store.size()) {
                        Item chosenItem = store.get(selection - 1);
                        cart.add(chosenItem);
                        System.out.println("Added " + chosenItem.getName() + " to your cart.");
                    } else {
                        System.out.println("Invalid item number.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Please enter a valid number.");
                }
            }
        }

        input.close();
    }
}
