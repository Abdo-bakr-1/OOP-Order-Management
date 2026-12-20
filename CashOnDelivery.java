public class CashOnDelivery implements PaymentMethod {
    private static final double FIXED_FEE = 25.00;
    private static final double MAX_CASH_AMOUNT = 5000.00;

    public CashOnDelivery() {
    }

    @Override
    public String getName() {
        return "Cash on Delivery";
    }

    @Override
    public double calculateFee(double orderTotal) {
        return FIXED_FEE;
    }

    @Override
    public boolean pay(double amount) {
        return Double.isFinite(amount) && amount <= MAX_CASH_AMOUNT;
    }
}
