public class Product {
    private final String sku;
    private final String name;
    private final String category;
    private final long priceKopecks;
    private final int quantity;

    public Product(String sku, String name, String category, long priceKopecks, int quantity) {
        if (sku == null || sku.isBlank()) {
            throw new IllegalArgumentException("Артикул не должен быть пустым");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Название не должно быть пустым");
        }
        if (category == null || category.isBlank()) {
            throw new IllegalArgumentException("Категория не должна быть пустой");
        }
        if (priceKopecks <= 0) {
            throw new IllegalArgumentException("Цена должна быть больше нуля");
        }
        if (quantity < 0) {
            throw new IllegalArgumentException("Остаток не может быть отрицательным");
        }
        this.sku = sku;
        this.name = name;
        this.category = category;
        this.priceKopecks = priceKopecks;
        this.quantity = quantity;
    }

    public String getSku() {
        return sku;
    }
    public String getName() {
        return name;
    }
    public String getCategory() {
        return category;
    }
    public long getPriceKopecks() {
        return priceKopecks;
    }
    public int getQuantity() {
        return quantity;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Product other = (Product) obj;
        return sku.equals(other.sku);
    }

    @Override
    public int hashCode() {
        return sku.hashCode();
    }

    @Override
    public String toString() {
        return sku + ": " + name + " (" + category + ", " + priceKopecks + " коп., остаток: " + quantity + ")";
    }
}
