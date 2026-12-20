# ShopEase Order Management System

A console-based Order Management System written in pure Java (standard JDK only) practicing encapsulation, inheritance, abstraction, interfaces, runtime polymorphism, and enums.

## Java Version

- Built and tested with **OpenJDK 21.0.13.1** (`javac 21.0.13.1`).

## How to Compile and Run

Open a terminal inside this folder and run:

```bash
javac *.java
java Main
```

## Project Structure

- `OrderStatus.java` — Enum for order lifecycle states (`PENDING`, `PAID`, `SHIPPED`, `DELIVERED`, `CANCELLED`) with labels and transition rules (`canMoveTo`).
- `Product.java` — Abstract parent class holding shared product fields, validation, and abstract pricing contracts.
- `RegularProduct.java` — Standard price product (`basePrice * quantity`).
- `BulkProduct.java` — Product with a percentage discount when quantity reaches the bulk threshold.
- `FragileProduct.java` — Product with a per-unit packaging fee.
- `OrderItem.java` — Order line pairing a `Product` reference with a quantity (1–50).
- `PaymentMethod.java` — Interface declaring `getName()`, `calculateFee(double)`, and `pay(double)`.
- `CashOnDelivery.java` — Fixed 25.00 fee; declined if amount exceeds 5000.00.
- `CardPayment.java` — 2% fee; validates 16-digit card number and masks it to the last 4 digits; declined if amount exceeds available limit.
- `WalletPayment.java` — 0.00 fee; validates 11-digit phone number starting with `01`; declined if balance is insufficient.
- `Order.java` — Manages items, totals, polymorphic payment processing, status transitions, and cancellation refunds.
- `Store.java` — Holds the 6-product catalog, manages all orders in memory, and assigns sequential IDs starting at `ORD-1001`.
- `Main.java` — Interactive console menu (options 0–10) handling input parsing and exception reporting.
- `sample-run.txt` — Captured terminal session covering all three payment methods, declined payments, cancellation with refund, and validation/state errors.

## Known Limitations / Incomplete Items

None. All mandatory requirements from the assignment specification are implemented and verified. (Data is stored in memory only and resets when the program exits, as specified.)
