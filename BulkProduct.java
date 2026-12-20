import java.util.Locale;

public class BulkProduct extends Product {
    private final int bulkThreshold;
    private final double discountPercent;

    public BulkProduct(String id, String name, double basePrice, int bulkThreshold, double discountPercent) {
        super(id, name, basePrice);
        if (bulkThreshold < 2) {
            throw new IllegalArgumentException("Bulk threshold must be at least 2.");
        }
        if (!Double.isFinite(discountPercent) || discountPercent <= 0 || discountPercent > 50) {
            throw new IllegalArgumentException("Discount percent must be greater than 0 and at most 50.");
        }
        this.bulkThreshold = bulkThreshold;
        this.discountPercent = discountPercent;
    }

    @Override
    public double calculateItemTotal(int quantity) {
        validateQuantity(quantity);
        double total = getBasePrice() * quantity;
        if (quantity >= bulkThreshold) {
            total -= total * (discountPercent / 100.0);
        }
        return total;
    }

    @Override
    public String getPricingNote() {
        if (discountPercent == Math.floor(discountPercent)) {
            return String.format(Locale.US, "%.0f%% off when buying %d or more", discountPercent, bulkThreshold);
        }
        return String.format(Locale.US, "%.2f%% off when buying %d or more", discountPercent, bulkThreshold);
    }
}
