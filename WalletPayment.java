public class WalletPayment implements PaymentMethod {
    private final String phoneNumber;
    private double balance;

    public WalletPayment(String phoneNumber, double balance) {
        if (phoneNumber == null || !phoneNumber.matches("01\\d{9}")) {
            throw new IllegalArgumentException("Phone number must be exactly 11 digits starting with 01.");
        }
        if (!Double.isFinite(balance) || balance < 0) {
            throw new IllegalArgumentException("Wallet balance cannot be negative.");
        }
        this.phoneNumber = phoneNumber;
        this.balance = balance;
    }

    @Override
    public String getName() {
        return "Wallet " + phoneNumber;
    }

    @Override
    public double calculateFee(double orderTotal) {
        return 0.00;
    }

    @Override
    public boolean pay(double amount) {
        if (Double.isFinite(amount) && balance >= amount) {
            balance -= amount;
            return true;
        }
        return false;
    }
}
