public class CardPayment implements PaymentMethod {
    private static final double FEE_RATE = 0.02;

    private final String cardHolderName;
    private final String cardNumber;
    private double availableLimit;

    public CardPayment(String cardHolderName, String cardNumber, double availableLimit) {
        if (cardHolderName == null || cardHolderName.isBlank()) {
            throw new IllegalArgumentException("Card holder name cannot be empty.");
        }
        if (cardNumber == null || !cardNumber.matches("\\d{16}")) {
            throw new IllegalArgumentException("Card number must be exactly 16 digits.");
        }
        if (!Double.isFinite(availableLimit) || availableLimit <= 0) {
            throw new IllegalArgumentException("Available limit must be greater than 0.");
        }
        this.cardHolderName = cardHolderName.trim();
        this.cardNumber = cardNumber;
        this.availableLimit = availableLimit;
    }

    @Override
    public String getName() {
        return "Card ending " + cardNumber.substring(12);
    }

    @Override
    public double calculateFee(double orderTotal) {
        return orderTotal * FEE_RATE;
    }

    @Override
    public boolean pay(double amount) {
        if (Double.isFinite(amount) && amount <= availableLimit) {
            availableLimit -= amount;
            return true;
        }
        return false;
    }
}
