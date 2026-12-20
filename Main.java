import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Store store = new Store();
        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                printMenu();
                String line = readLine(scanner, "Choose an option: ");
                if (line == null) {
                    break;
                }
                int choice;
                try {
                    choice = parseInt(line);
                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                    System.out.println();
                    continue;
                }

                try {
                    switch (choice) {
                        case 1 -> viewProducts(store);
                        case 2 -> createOrder(store, scanner);
                        case 3 -> addProductToOrder(store, scanner);
                        case 4 -> removeProductFromOrder(store, scanner);
                        case 5 -> viewOrderDetails(store, scanner);
                        case 6 -> payForOrder(store, scanner);
                        case 7 -> shipOrder(store, scanner);
                        case 8 -> deliverOrder(store, scanner);
                        case 9 -> cancelOrder(store, scanner);
                        case 10 -> viewAllOrders(store);
                        case 0 -> {
                            System.out.println("Goodbye!");
                            running = false;
                        }
                        default -> System.out.println("Error Invalid option");
                    }
                } catch (IllegalArgumentException | IllegalStateException e) {
                    System.out.println(e.getMessage());
                }
                if (running) {
                    System.out.println();
                }
            }
        }
    }

    private static void printMenu() {
        System.out.println("===== ShopEase Order Manager =====");
        System.out.println("1. View products");
        System.out.println("2. Create new order");
        System.out.println("3. Add product to order");
        System.out.println("4. Remove product from order");
        System.out.println("5. View order details");
        System.out.println("6. Pay for order");
        System.out.println("7. Ship order");
        System.out.println("8. Mark order as delivered");
        System.out.println("9. Cancel order");
        System.out.println("10. View all orders");
        System.out.println("0. Exit");
    }

    private static void viewProducts(Store store) {
        System.out.println("--- Product Catalog ---");
        System.out.printf("%-4s %-18s %10s  %s%n", "ID", "Name", "Price", "Pricing");
        for (Product product : store.getCatalog()) {
            System.out.printf(
                    Locale.US,
                    "%-4s %-18s %10s  %s%n",
                    product.getId(),
                    product.getName(),
                    formatAmount(product.getBasePrice()),
                    product.getPricingNote()
            );
        }
    }

    private static void createOrder(Store store, Scanner scanner) {
        String customerName = requireLine(scanner, "Customer name: ");
        Order order = store.createOrder(customerName);
        System.out.println("Order created");
    }

    private static void addProductToOrder(Store store, Scanner scanner) {
        String orderId = requireLine(scanner, "Order ID: ");
        Order order = store.findOrder(orderId);
        String productId = requireLine(scanner, "Product ID: ");
        Product product = store.findProduct(productId);
        int quantity = parseInt(requireLine(scanner, "Quantity: "));
        OrderItem item = order.addItem(product, quantity);
        System.out.println("Added to order");
    }

    private static void removeProductFromOrder(Store store, Scanner scanner) {
        String orderId = requireLine(scanner, "Order ID: ");
        Order order = store.findOrder(orderId);
        String productId = requireLine(scanner, "Product ID: ");
        order.removeItem(productId);
        System.out.println("Removed from order");
    }

    private static void viewOrderDetails(Store store, Scanner scanner) {
        String orderId = requireLine(scanner, "Order ID: ");
        Order order = store.findOrder(orderId);
        System.out.println("Order details");
        List<OrderItem> items = order.getItems();
        if (items.isEmpty()) {
            System.out.println("(no items yet)");
        } else {
            System.out.printf("%-3s %-20s %5s %12s%n", "#", "Product", "Qty", "Line Total");
            for (int i = 0; i < items.size(); i++) {
                OrderItem item = items.get(i);
                System.out.printf(
                        Locale.US,
                        "%-3d %-20s %5d %12s%n",
                        i + 1,
                        item.getProduct().getName(),
                        item.getQuantity(),
                        formatAmount(item.getTotal())
                );
            }
        }
        System.out.println("----------------------------------------------");
        System.out.println("Order Total: " + formatAmount(order.calculateTotal()));
        if (!order.getPaymentMethodName().isEmpty()) {
            System.out.println("Paid with: " + order.getPaymentMethodName());
            System.out.println(
                    "Fee: " + formatAmount(order.getPaymentFee())
                            + " | Amount charged: " + formatAmount(order.getAmountPaid())
            );
        }
    }

    private static void payForOrder(Store store, Scanner scanner) {
        String orderId = requireLine(scanner, "Order ID: ");
        Order order = store.findOrder(orderId);
        System.out.println("Pay for order");
        int methodChoice = parseInt(requireLine(scanner, "Choose method: "));

        PaymentMethod method = switch (methodChoice) {
            case 1 -> new CashOnDelivery();
            case 2 -> {
                String holderName = requireLine(scanner, "Card holder name: ");
                String cardNumber = requireLine(scanner, "Card number: ").trim();
                double availableLimit = parseDouble(requireLine(scanner, "Available limit: "));
                yield new CardPayment(holderName, cardNumber, availableLimit);
            }
            case 3 -> {
                String phoneNumber = requireLine(scanner, "Phone number: ").trim();
                double balance = parseDouble(requireLine(scanner, "Balance: "));
                yield new WalletPayment(phoneNumber, balance);
            }
            default -> throw new IllegalArgumentException("Invalid payment method option.");
        };

        boolean paid = order.pay(method);
        if (paid) {
            System.out.println("Payment successful");
        } else {
            System.out.println(
                    "Payment declined by " + method.getName()
                            + ". Order " + order.getOrderId() + " is still " + order.getStatus() + "."
            );
        }
    }

    private static void shipOrder(Store store, Scanner scanner) {
        String orderId = requireLine(scanner, "Order ID: ");
        Order order = store.findOrder(orderId);
        order.ship();
        System.out.println("Now shipping");
    }

    private static void deliverOrder(Store store, Scanner scanner) {
        String orderId = requireLine(scanner, "Order ID: ");
        Order order = store.findOrder(orderId);
        order.deliver();
        System.out.println("Delivered");
    }

    private static void cancelOrder(Store store, Scanner scanner) {
        String orderId = requireLine(scanner, "Order ID: ");
        Order order = store.findOrder(orderId);
        double refund = order.cancel();
        System.out.println("Cancelled");
        if (refund > 0) {
            System.out.println(
                    "Refund: " + formatAmount(refund)
                            + " (the payment fee of " + formatAmount(order.getPaymentFee()) + " is not refunded)"
            );
        } else {
            System.out.println("No refund is needed.");
        }
    }

    private static void viewAllOrders(Store store) {
        List<Order> orders = store.getAllOrders();
        if (orders.isEmpty()) {
            System.out.println("No orders yet.");
            return;
        }
        System.out.println("--- All Orders ---");
        System.out.printf("%-10s %-18s %6s %10s  %s%n", "Order ID", "Customer", "Lines", "Total", "Status");
        for (Order order : orders) {
            System.out.printf(
                    Locale.US,
                    "%-10s %-18s %6d %10s  %s%n",
                    order.getOrderId(),
                    order.getCustomerName(),
                    order.getItems().size(),
                    formatAmount(order.calculateTotal()),
                    order.getStatus()
            );
        }
    }

    private static String readLine(Scanner scanner, String prompt) {
        System.out.print(prompt);
        if (!scanner.hasNextLine()) {
            return null;
        }
        return scanner.nextLine();
    }

    private static String requireLine(Scanner scanner, String prompt) {
        String line = readLine(scanner, prompt);
        if (line == null) {
            throw new IllegalStateException("Unexpected end of input.");
        }
        return line;
    }

    private static int parseInt(String input) {
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Please enter a valid number.");
        }
    }

    private static double parseDouble(String input) {
        try {
            double value = Double.parseDouble(input.trim());
            if (!Double.isFinite(value)) {
                throw new IllegalArgumentException("Please enter a valid number.");
            }
            return value;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Please enter a valid number.");
        }
    }

    private static String formatAmount(double amount) {
        return String.format(Locale.US, "%.2f", amount);
    }
}
