package inventory;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public class InventoryService {

    private final ConcurrentMap<String, ProductStock> inventory = new ConcurrentHashMap<>();

    public void addProduct(String productId, int initialQuantity) {
        ProductStock newProduct = new ProductStock(productId, initialQuantity);
        ProductStock existingProduct = inventory.putIfAbsent(productId, newProduct);
        if (existingProduct != null) {
            throw new IllegalArgumentException("Product already exists");
        }
    }

    public void reserveStock(String productId, int requestedQuantity) {
        ProductStock product = getProductOrThrow(productId);
        product.deductStock(requestedQuantity);
    }

    public void restock(String productId, int amount) {
        ProductStock product = getProductOrThrow(productId);
        product.addStock(amount);
    }

    public int getAvailableStock(String productId) {
        return getProductOrThrow(productId).getQuantity();
    }

    private ProductStock getProductOrThrow(String productId) {
        if (productId == null || productId.isBlank()) {
            throw new ProductNotFoundException("Product: " + productId + " Not Found!");
        }
        ProductStock productStock = inventory.get(productId);
        if (productStock == null) {
            throw new ProductNotFoundException("Product: " + productId + " Not Found!");
        }
        return productStock;
    }


}
