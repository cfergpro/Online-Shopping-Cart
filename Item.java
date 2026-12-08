public abstract class Item { //This class creates items for the online store.
    private final String name; double basePrice; //Initializes a name and price for each item to be made.

    public Item(String name, double basePrice) { //Constructs the item using the provided name and price.
        this.name = name;
        this.basePrice = basePrice;
    }

    public String getName() { //Returns the name of the target item.
        return name;
    }

    public double getBasePrice() { //Returns the price of the target item.
        return basePrice;
    }

    public abstract double calculateFinalPrice();

    @Override
    public String toString() {
        return String.format("%s - $%.2f", name, calculateFinalPrice());
    }
}
