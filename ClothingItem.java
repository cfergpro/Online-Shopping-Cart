
public class ClothingItem extends Item {

    private String department;
    private String size;
    private String color;

    public ClothingItem(String name, double basePrice, String department, String size, String color) {
        super(name, basePrice);

        if (department == null || department.trim().isEmpty()) {
            throw new IllegalArgumentException("Department cannot be empty.");
        }

        if (size == null || size.trim().isEmpty()) {
            throw new IllegalArgumentException("Size cannot be empty.");
        }

        if (color == null || color.trim().isEmpty()) {
            throw new IllegalArgumentException("Color cannot be empty.");
        }

        this.department = department;
        this.size = size;
        this.color = color;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    @Override
    public double calculateFinalPrice() {
        if (department.equalsIgnoreCase("Kids")) {
            return getBasePrice() * 0.85;
        } else {
            return getBasePrice();
        }
    }

    @Override
    public String toString() {
        String discountTag = department.equalsIgnoreCase("Kids") ? " [15% Kids Discount]" : "";

        return String.format("%s [%s | Size %s | %s]%s - $%.2f",
                getName(), department, size, color, discountTag, calculateFinalPrice());
    }
}
