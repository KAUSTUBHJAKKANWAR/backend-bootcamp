package inventory;

public class ProductStock {
    private final String productId;
    private int quantity;

    public ProductStock(String productId, int initialQuantity) {
        if (productId == null || productId.isBlank()) {
            throw new IllegalArgumentException("Product Id is required!");
        }
        if (initialQuantity < 0) {
            throw new IllegalArgumentException("Initial quantity cannot be negative");
        }
        this.productId = productId;
        this.quantity = initialQuantity;
    }

    public synchronized void addStock(int requestedStock) {
        if (requestedStock <= 0) {
            throw new IllegalArgumentException("Cannot add  0 or Negative Stock");
        }
        this.quantity += requestedStock;
    }

    public synchronized void deductStock(int requestedStock) {
        if (requestedStock <= 0) {
            throw new IllegalArgumentException("Cannot deduct  0 or Negative Stock");
        }
        if (requestedStock > this.quantity) {
            throw new InsufficientStockException(" Out Of Stock!");
        }
        this.quantity -= requestedStock;
    }


    public String getProductId() {
        return productId;
    }

     public synchronized int getQuantity() {
        return quantity;
    }
}
