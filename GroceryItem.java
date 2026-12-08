public class GroceryItem extends Item {
    private int daysUntilExpiration;
    private boolean isOrganic;

    public GroceryItem(String name, double basePrice, int daysUntilExpiration, boolean isOrganic) {
        super(name, basePrice);
        setDaysUntilExpiration(daysUntilExpiration);
        this.isOrganic = isOrganic;
    }

    public int getDaysUntilExpiration() {
        return daysUntilExpiration;
    }

    public void setDaysUntilExpiration(int daysUntilExpiration) {
        if (daysUntilExpiration < 0) {
            throw new IllegalArgumentException("Days until expiration cannot be negative.");
        }
        this.daysUntilExpiration = daysUntilExpiration;
    }

    public boolean isOrganic() {
        return isOrganic;
    }

    public void setOrganic(boolean isOrganic) {
        this.isOrganic = isOrganic;
    }

    @Override
    public double calculateFinalPrice() {
        if (daysUntilExpiration <= 2) {
            return getBasePrice() * 0.50;
        }
        return getBasePrice();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(getName());
        if (isOrganic) {
            sb.append(" [Organic]");
        }
        if (daysUntilExpiration <= 2) {
            sb.append(" [EXPIRING IN ").append(daysUntilExpiration).append("d - 50% OFF]");
        }
        sb.append(String.format(" - $%.2f", calculateFinalPrice()));
        return sb.toString();
    }
}
