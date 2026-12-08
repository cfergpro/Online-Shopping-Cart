
public class ElectronicsItem extends Item {

    private String brand;
    private int warrantyMonths;

    public ElectronicsItem(String name, double basePrice, String brand, int warrantyMonths) {
        super(name, basePrice);

        if (brand == null || brand.trim().isEmpty()) {
            throw new IllegalArgumentException("Brand cannot be empty.");
        }

        if (warrantyMonths < 0) {
            throw new IllegalArgumentException("Warranty months cannot be negative.");
        }

        this.brand = brand;
        this.warrantyMonths = warrantyMonths;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        if (brand == null || brand.trim().isEmpty()) {
            throw new IllegalArgumentException("Brand cannot be empty.");
        }
        this.brand = brand;
    }

    public int getWarrantyMonths() {
        return warrantyMonths;
    }

    public void setWarrantyMonths(int warrantyMonths) {
        if (warrantyMonths < 0) {
            throw new IllegalArgumentException("Warranty months cannot be negative.");
        }
        this.warrantyMonths = warrantyMonths;
    }

    @Override
    public double calculateFinalPrice() {
        double warrantyFee = (warrantyMonths >= 24) ? 25.0 : 0.0;
        return (getBasePrice() + warrantyFee) * 1.07;
    }

    @Override
    public String toString() {
        return String.format("%s %s (%d-mo warranty, incl. tax) - $%.2f",
                brand, getName(), warrantyMonths, calculateFinalPrice());
    }
}
