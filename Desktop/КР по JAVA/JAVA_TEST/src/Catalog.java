import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class Catalog {
    private final Map<String, Product> products = new LinkedHashMap<>();

    public void add(Product product) {
        if (product == null) {
            throw new IllegalArgumentException("Товар не должен быть null");
        }
        if (products.containsKey(product.getSku())) {
            throw new IllegalArgumentException("Товар с артикулом " + product.getSku() + " уже существует");
        }
        products.put(product.getSku(), product);
    }

    public Optional<Product> findBySku(String sku) {
        return Optional.ofNullable(products.get(sku));
    }

    public boolean remove(String sku) {
        return products.remove(sku) != null;
    }

    public List<Product> getAll() {
        return new ArrayList<>(products.values());
    }

    public List<String> namesInStock(String category) {
        return products.values().stream()
                .filter(p -> p.getCategory().equals(category))
                .filter(p -> p.getQuantity() > 0)
                .sorted(Comparator.comparingLong(Product::getPriceKopecks))
                .map(Product::getName)
                .toList();
    }

    public Map<String, List<Product>> groupByCategory() {
        return products.values().stream()
                .collect(Collectors.groupingBy(Product::getCategory));
    }
}