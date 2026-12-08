import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class CheckoutApp extends Application {

    // 1. OUR SHOPPING CART OBJECT
    ShoppingCart cart = new ShoppingCart();

    // 2. SCREEN ELEMENTS (Lists, Labels, Text Box)
    ListView<Item> storeList = new ListView<Item>();
    ListView<Item> cartList = new ListView<Item>();
    Label totalLabel = new Label("Total: $0.00");
    Label messageLabel = new Label("Welcome! Select an item and click Add.");
    TextField walletBox = new TextField();

    @Override
    public void start(Stage stage) {

        // --- STEP 1: PUT OUR 13 ITEMS INTO THE STORE LIST ---
        // 5 Electronics
        storeList.getItems().add(new ElectronicsItem("Pro Laptop", 999.99, "Dell", 24));
        storeList.getItems().add(new ElectronicsItem("Headphones", 199.99, "Sony", 12));
        storeList.getItems().add(new ElectronicsItem("11-inch Tablet", 449.99, "Apple", 24));
        storeList.getItems().add(new ElectronicsItem("Smartwatch", 249.99, "Samsung", 12));
        storeList.getItems().add(new ElectronicsItem("Keyboard", 89.99, "Logitech", 12));

        // 4 Clothing Items (Men, Women, Kids)
        storeList.getItems().add(new ClothingItem("Winter Parka", 89.99, "Men", "L", "Navy"));
        storeList.getItems().add(new ClothingItem("Knit Sweater", 45.00, "Women", "M", "Burgundy"));
        storeList.getItems().add(new ClothingItem("Graphic Hoodie", 35.00, "Kids", "S", "Green"));
        storeList.getItems().add(new ClothingItem("Sneakers", 65.00, "Women", "8", "White"));

        // 4 Groceries
        storeList.getItems().add(new GroceryItem("Organic Milk", 4.99, 1, true));
        storeList.getItems().add(new GroceryItem("Sourdough Bread", 5.50, 2, false));
        storeList.getItems().add(new GroceryItem("Apples Bag", 6.99, 7, true));
        storeList.getItems().add(new GroceryItem("Cheddar Cheese", 8.50, 14, false));

        // --- STEP 2: CREATE THE 3 BUTTONS ---
        Button addBtn = new Button("Add to Cart");
        Button removeBtn = new Button("Remove from Cart");
        Button checkoutBtn = new Button("Checkout & Pay");

        // --- STEP 3: TELL EACH BUTTON WHAT TO DO WHEN CLICKED ---

        // Button 1: Add selected store item to cart
        addBtn.setOnAction(e -> {
            Item picked = storeList.getSelectionModel().getSelectedItem();
            if (picked != null) {
                cart.addItem(picked);
                updateScreen();
                messageLabel.setText("Added: " + picked.getName());
            }
        });

        // Button 2: Remove selected item from cart
        removeBtn.setOnAction(e -> {
            Item picked = cartList.getSelectionModel().getSelectedItem();
            if (picked != null) {
                cart.removeItem(picked);
                updateScreen();
                messageLabel.setText("Removed: " + picked.getName());
            }
        });

        // Button 3: Check wallet money and print receipt
        checkoutBtn.setOnAction(e -> {
            if (cart.isEmpty()) {
                messageLabel.setText("Your cart is empty! Add some items first.");
                return;
            }

            if (walletBox.getText().isEmpty()) {
                messageLabel.setText("Please enter how much money you have first!");
                return;
            }

            double total = cart.calculateTotal();
            double money = Double.parseDouble(walletBox.getText());

            if (money < total) {
                messageLabel.setText("WOW you're broke!! Next time check your wallet before buying anything!");
            } else {
                messageLabel.setText("Oh, you're rich damn! Receipt printed in Console!");
                System.out.println(cart.generateReceiptAndSave());
                cart.clearCart();
                walletBox.clear();
                updateScreen();
            }
        });

        // --- STEP 4: ARRANGE EVERYTHING ON THE WINDOW ---
        VBox leftSide = new VBox(10, new Label("Store Items"), storeList, addBtn);
        VBox rightSide = new VBox(10, new Label("Your Cart"), cartList, removeBtn,
                totalLabel, new Label("Enter Wallet Money ($):"), walletBox, checkoutBtn);

        HBox bothSides = new HBox(20, leftSide, rightSide);
        VBox mainScreen = new VBox(15, bothSides, messageLabel);

        // --- STEP 5: SHOW THE WINDOW ---
        Scene scene = new Scene(mainScreen, 850, 500);
        stage.setTitle("Shopping Cart Project");
        stage.setScene(scene);
        stage.show();
    }

    // Helper method to refresh the cart list and total price on screen
    public void updateScreen() {
        cartList.getItems().setAll(cart.getItems());
        totalLabel.setText(String.format("Total: $%.2f", cart.calculateTotal()));
    }

    public static void main(String[] args) {
        launch(args);
    }
}
