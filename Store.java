import java.util.ArrayList;
import java.util.List;

public class Store {
    private final List<Product> catalog;
    private final List<Order> orders;
    private int nextOrderNumber;

    public Store() {
        this.catalog = new ArrayList<>();
        this.catalog.add(new RegularProduct("P1", "Wireless Mouse", 350.00));
        this.catalog.add(new BulkProduct("P2", "USB-C Cable", 120.00, 5, 10));
        this.catalog.add(new FragileProduct("P3", "Glass Vase", 480.00, 30.00));
        this.catalog.add(new BulkProduct("P4", "Notebook A5", 45.00, 10, 15));
        this.catalog.add(new RegularProduct("P5", "Desk Lamp", 900.00));
        this.catalog.add(new FragileProduct("P6", "Ceramic Mug Set", 260.00, 20.00));
        this.orders = new ArrayList<>();
        this.nextOrderNumber = 1001;
    }

    public List<Product> getCatalog() {
        return List.copyOf(catalog);
    }

    public Product findProduct(String productId) {
        if (productId == null || productId.isBlank()) {
            throw new IllegalArgumentException("Product ID cannot be empty.");
        }
        String target = productId.trim();
        for (Product product : catalog) {
            if (product.getId().equalsIgnoreCase(target)) {
                return product;
            }
        }
        throw new IllegalArgumentException("Product not found: " + target);
    }

    public Order createOrder(String customerName) {
        String orderId = "ORD-" + nextOrderNumber;
        Order order = new Order(orderId, customerName);
        orders.add(order);
        nextOrderNumber++;
        return order;
    }

    public Order findOrder(String orderId) {
        if (orderId == null || orderId.isBlank()) {
            throw new IllegalArgumentException("Order ID cannot be empty.");
        }
        String target = orderId.trim();
        for (Order order : orders) {
            if (order.getOrderId().equalsIgnoreCase(target)) {
                return order;
            }
        }
        throw new IllegalArgumentException("Order not found: " + target);
    }

    public List<Order> getAllOrders() {
        return List.copyOf(orders);
    }
}
