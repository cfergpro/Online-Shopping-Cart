import java.util.ArrayList;

public class ShoppingCart {

	    // 1. FIELD (Attribute)
	    // This list holds all items added to the cart.
	    // Because its type is Item, it can hold ElectronicsItem, GroceryItem, and ClothingItem together.
	    private ArrayList<Item> cartItems;

	    // 2. CONSTRUCTOR
	    // Runs when we create a new cart: ShoppingCart cart = new ShoppingCart();
	    public ShoppingCart() {
	        cartItems = new ArrayList<Item>(); // Starts as an empty list
	    }

	    // 3. BASIC CART METHODS

	    // Adds one item to the cart
	    public void addItem(Item item) {
	        if (item != null) {
	            cartItems.add(item);
	        }
	    }

	    // Removes one item from the cart (returns true if found and removed)
	    public boolean removeItem(Item item) {
	        return cartItems.remove(item);
	    }

	    // Removes everything from the cart
	    public void clearCart() {
	        cartItems.clear();
	    }

	    // Returns the full list of items in the cart
	    public ArrayList<Item> getItems() {
	        return cartItems;
	    }

	    // Returns how many items are currently in the cart
	    public int getItemCount() {
	        return cartItems.size();
	    }

	    // Returns true if the cart has 0 items, false otherwise
	    public boolean isEmpty() {
	        return cartItems.isEmpty();
	    }

	    // 4. RECURSIVE TOTAL PRICE CALCULATION

	    // Public method that anyone can call to get the final total price
	    public double calculateTotal() {
	        // Start recursion at the first item (index 0)
	        return calculateTotalRecursive(0);
	    }

	    // Private recursive helper method
	    private double calculateTotalRecursive(int index) {
	        // BASE CASE: If index reaches the end of the list, stop and return 0
	        if (index >= cartItems.size()) {
	            return 0.0;
	        }

	        // RECURSIVE STEP:
	        // Get the current item at 'index'
	        Item currentItem = cartItems.get(index);

	        // Get its final price (automatically uses the subclass's discount/tax rules)
	        double currentPrice = currentItem.calculateFinalPrice();

	        // Add this item's price to the total of the remaining items (index + 1)
	        return currentPrice + calculateTotalRecursive(index + 1);
	    }

	    // 5. RECURSIVE SAVINGS CALCULATION

	    // Public method to get the total money saved from discounts
	    public double calculateTotalSavings() {
	        return calculateSavingsRecursive(0);
	    }

	    // Private recursive helper method for savings
	    private double calculateSavingsRecursive(int index) {
	        // BASE CASE: Stop when we reach the end of the list
	        if (index >= cartItems.size()) {
	            return 0.0;
	        }

	        // Get the current item
	        Item currentItem = cartItems.get(index);

	        // Compare original price vs. final discounted price
	        double originalPrice = currentItem.getBasePrice();
	        double finalPrice = currentItem.calculateFinalPrice();
	        double savedOnThisItem = 0.0;

	        // Only count savings if the final price is lower than the original price
	        if (finalPrice < originalPrice) {
	            savedOnThisItem = originalPrice - finalPrice;
	        }

	        // Add this item's savings to the savings of the remaining items
	        return savedOnThisItem + calculateSavingsRecursive(index + 1);
	    }

	    // 6. FUNNY CASHIER COMMENTS

	    // Checks if the user bought a lot of groceries or electronics and returns a funny note
	    public String getFunnyCartNote() {
	        int groceryCount = 0;
	        int electronicsCount = 0;

	        // Loop through the cart and count each category using instanceof
	        for (int i = 0; i < cartItems.size(); i++) {
	            Item currentItem = cartItems.get(i);

	            if (currentItem instanceof GroceryItem) {
	                groceryCount++;
	            } else if (currentItem instanceof ElectronicsItem) {
	                electronicsCount++;
	            }
	        }

	        String note = "";

	        if (groceryCount >= 3) {
	            note = note + "Cashier Note: Oh, that's a LOT of groceries! Are you feeding a whole army?!\n";
	        }

	        if (electronicsCount >= 3) {
	            note = note + "Cashier Note: Look at all those electronics... are you building a NASA control room?!\n";
	        }

	        return note;
	    }

	    // 7. RECEIPT BUILDER

	    // Creates a neat text receipt listing every item, savings, final total, and funny notes
	    public String generateReceiptAndSave() {
	        String receipt = "==========================================\n";
	        receipt = receipt + "           STORE CHECKOUT RECEIPT         \n";
	        receipt = receipt + "==========================================\n\n";

	        // Loop through every item in the cart one by one
	        for (int i = 0; i < cartItems.size(); i++) {
	            Item currentItem = cartItems.get(i);
	            receipt = receipt + (i + 1) + ". " + currentItem.toString() + "\n";
	        }

	        receipt = receipt + "\n------------------------------------------\n";
	        receipt = receipt + "Total Items:    " + getItemCount() + "\n";
	        receipt = receipt + String.format("Total Savings: -$%.2f\n", calculateTotalSavings());
	        receipt = receipt + String.format("FINAL TOTAL:    $%.2f\n", calculateTotal());
	        receipt = receipt + "==========================================\n";

	        // Add funny cashier notes if they bought 3 or more groceries or electronics
	        String funnyNote = getFunnyCartNote();
	        if (!funnyNote.isEmpty()) {
	            receipt = receipt + "\n" + funnyNote;
	        }

	        return receipt;
	    }
	}


