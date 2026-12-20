import java.util.Locale;

public class FragileProduct extends Product {
    private final double packagingFee;

    public FragileProduct(String id, String name, double basePrice, double packagingFee) {
        super(id, name, basePrice);
        if (!Double.isFinite(packagingFee) || packagingFee < 0) {
            throw new IllegalArgumentException("Packaging fee cannot be negative.");
        }
        this.packagingFee = packagingFee;
    }

    @Override
    public double calculateItemTotal(int quantity) {
        validateQuantity(quantity);
        return (getBasePrice() + packagingFee) * quantity;
    }

    @Override
    public String getPricingNote() {
        return String.format(Locale.US, "+ %.2f packaging fee per unit", packagingFee);
    }
}
