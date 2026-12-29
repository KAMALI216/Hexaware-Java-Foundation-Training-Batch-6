import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.UnaryOperator;

class Order {

    private final int orderId;
    private String customerName;
    private double amount;
    private String pinCode;
    private boolean stockAvailable;
    private LocalDate couponExpiry;
    private String paymentMode;

    public Order(int orderId, String customerName,
                 double amount, String pinCode,
                 boolean stockAvailable,
                 LocalDate couponExpiry,
                 String paymentMode) {

        this.orderId = orderId;
        this.customerName = customerName;
        this.amount = amount;
        this.pinCode = pinCode;
        this.stockAvailable = stockAvailable;
        this.couponExpiry = couponExpiry;
        this.paymentMode = paymentMode;
    }

    public int getOrderId() {
        return orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getPinCode() {
        return pinCode;
    }

    public void setPinCode(String pinCode) {
        this.pinCode = pinCode;
    }

    public boolean isStockAvailable() {
        return stockAvailable;
    }

    public void setStockAvailable(boolean stockAvailable) {
        this.stockAvailable = stockAvailable;
    }

    public LocalDate getCouponExpiry() {
        return couponExpiry;
    }

    public void setCouponExpiry(LocalDate couponExpiry) {
        this.couponExpiry = couponExpiry;
    }

    public String getPaymentMode() {
        return paymentMode;
    }

    public void setPaymentMode(String paymentMode) {
        this.paymentMode = paymentMode;
    }

    @Override
    public String toString() {
        return String.format(
                "%d | %s | %.2f | %s | %b | %s | %s",
                orderId, customerName, amount, pinCode,
                stockAvailable, couponExpiry, paymentMode
        );
    }
}

class OrderService {

    // Task 1: Individual predicates

    public static final Predicate<Order> validAmount =
            order -> Double.isFinite(order.getAmount())
                    && order.getAmount() > 0;

    public static final Predicate<Order> validPincode =
            order -> order.getPinCode() != null
                    && order.getPinCode().matches("[0-9]{6}");

    public static final Predicate<Order> validStock =
            Order::isStockAvailable;

    public static final Predicate<Order> validCoupon =
            order -> order.getCouponExpiry() != null
                    && !order.getCouponExpiry()
                    .isBefore(LocalDate.now());

    public static final Predicate<Order> validPayment =
            order -> "UPI".equalsIgnoreCase(order.getPaymentMode())
                    || "CARD".equalsIgnoreCase(order.getPaymentMode())
                    || "COD".equalsIgnoreCase(order.getPaymentMode());

    // Task 2: Combining predicates

    public static final Predicate<Order> validOrder =
            validAmount.and(validPincode)
                    .and(validStock)
                    .and(validCoupon)
                    .and(validPayment);

    public static final Predicate<Order> invalidOrder =
            validOrder.negate();

    public static final Predicate<Order> amountOrStock =
            validAmount.or(validStock);

    // Task 3: Function

    public static final Function<Order, Double> getAmount =
            Order::getAmount;

    // UnaryOperator - Apply 10% discount

    public static final UnaryOperator<Double> applyDiscount =
            amount -> amount - (amount * 10 / 100);

    // BiFunction - Calculate tax

    public static final BiFunction<Double, Double, Double> calculateTax =
            (amount, taxRate) -> amount * taxRate / 100;

    // BiFunction - Calculate payable amount

    public static final BiFunction<Double, Double, Double> payableAmount =
            (amount, tax) -> amount + tax;

    // Task 4: Traditional null handling

    public static Order findOrderWithoutOptional(
            List<Order> orders, int id) {

        for (Order order : orders) {
            if (order.getOrderId() == id) {
                return order;
            }
        }

        return null;
    }

    // Searching using Optional

    public static Optional<Order> findOrderById(
            List<Order> orders, int id) {

        for (Order order : orders) {
            if (order.getOrderId() == id) {
                return Optional.of(order);
            }
        }

        return Optional.empty();
    }

    // Task 6: Test case validation

    public static void testOrder(Order order, boolean expected) {

        boolean actual = validOrder.test(order);

        System.out.printf(
                "Order %d | Expected: %b | Actual: %b | %s%n",
                order.getOrderId(),
                expected,
                actual,
                actual == expected ? "PASS" : "FAIL"
        );
    }
}

public class Main {

    public static void main(String[] args) {

        LocalDate validDate = LocalDate.now().plusDays(5);
        LocalDate expiredDate = LocalDate.now().minusDays(5);

        List<Order> orders = new ArrayList<>();

        orders.add(new Order(
                101, "Anita", 1500,
                "600001", true, validDate, "UPI"));

        orders.add(new Order(
                102, "Divya", -500,
                "600002", true, validDate, "CARD"));

        orders.add(new Order(
                103, "Karthik", 2000,
                "123", true, validDate, "COD"));

        orders.add(new Order(
                104, "Priya", 3000,
                "600004", false, validDate, "UPI"));

        orders.add(new Order(
                105, "Arun", 1200,
                "600005", true, expiredDate, "CARD"));

        orders.add(new Order(
                106, "Meera", 1800,
                "600006", true, validDate, "CHEQUE"));

        orders.add(new Order(
                107, "Bharath", 2500,
                "600007", true, validDate, "COD"));

        orders.add(new Order(
                108, "Asha", 0,
                "600008", true, validDate, "UPI"));

        orders.add(new Order(
                109, "Ram", 4500,
                "600009", true, validDate, "CARD"));

        orders.add(new Order(
                110, "Kumar", 900,
                "600010", true, validDate, "UPI"));

        System.out.println("\nAll Orders");

        orders.forEach(System.out::println);

        // Task 1: Individual validation results

        System.out.println("\nIndividual Validation Results");

        for (Order order : orders) {

            System.out.printf(
                    "%d | Amount: %b | Pincode: %b | Stock: %b"
                            + " | Coupon: %b | Payment: %b%n",

                    order.getOrderId(),
                    OrderService.validAmount.test(order),
                    OrderService.validPincode.test(order),
                    OrderService.validStock.test(order),
                    OrderService.validCoupon.test(order),
                    OrderService.validPayment.test(order)
            );
        }

        // Task 2: Combined predicates

        System.out.println("\nValid Orders");

        orders.stream()
                .filter(OrderService.validOrder)
                .forEach(System.out::println);

        System.out.println("\nInvalid Orders");

        orders.stream()
                .filter(OrderService.invalidOrder)
                .forEach(System.out::println);

        System.out.println("\nValid Amount OR Available Stock");

        orders.stream()
                .filter(OrderService.amountOrStock)
                .forEach(System.out::println);

        // Task 3: Payment calculation

        System.out.println("\nPayment Report");

        System.out.printf(
                "%-10s %-12s %-15s %-12s %-12s%n",
                "Order ID", "Amount", "After Discount",
                "Tax", "Payable"
        );

        for (Order order : orders) {

            if (OrderService.validOrder.test(order)) {

                double amount =
                        OrderService.getAmount.apply(order);

                double discountedAmount =
                        OrderService.applyDiscount.apply(amount);

                double tax =
                        OrderService.calculateTax.apply(
                                discountedAmount, 18.0);

                double payable =
                        OrderService.payableAmount.apply(
                                discountedAmount, tax);

                System.out.printf(
                        "%-10d %-12.2f %-15.2f %-12.2f %-12.2f%n",
                        order.getOrderId(),
                        amount,
                        discountedAmount,
                        tax,
                        payable
                );
            }
        }

        // Task 4: Without Optional

        System.out.println("\nWithout Optional");

        Order result =
                OrderService.findOrderWithoutOptional(orders, 999);

        if (result != null) {
            System.out.println(result.getCustomerName());
        } else {
            System.out.println("Order not found");
        }

        // With Optional

        System.out.println("\nWith Optional");

        Optional<Order> foundOrder =
                OrderService.findOrderById(orders, 101);

        // isPresent() and get()

        if (foundOrder.isPresent()) {
            System.out.println(foundOrder.get());
        }

        // ifPresent()

        OrderService.findOrderById(orders, 107)
                .ifPresent(System.out::println);

        // map() and orElse()

        String customerName =
                OrderService.findOrderById(orders, 107)
                        .map(Order::getCustomerName)
                        .orElse("Customer not found");

        System.out.println("Customer Name: " + customerName);

        // Retrieve amount

        double foundAmount =
                OrderService.findOrderById(orders, 109)
                        .map(Order::getAmount)
                        .orElse(0.0);

        System.out.println("Order Amount: " + foundAmount);

        // Default amount for missing order

        double missingAmount =
                OrderService.findOrderById(orders, 999)
                        .map(Order::getAmount)
                        .orElse(0.0);

        System.out.println("Missing Order Amount: " + missingAmount);

        // orElseGet()

        String unknownCustomer =
                OrderService.findOrderById(orders, 999)
                        .map(Order::getCustomerName)
                        .orElseGet(() -> "Unknown Customer");

        System.out.println(unknownCustomer);

        // Optional filter()

        String filteredOrder =
                OrderService.findOrderById(orders, 102)
                        .filter(OrderService.validOrder)
                        .map(Order::getCustomerName)
                        .orElse("Order invalid or not found");

        System.out.println(filteredOrder);

        // orElseThrow()

        try {

            Order requiredOrder =
                    OrderService.findOrderById(orders, 500)
                            .orElseThrow(() ->
                                    new IllegalArgumentException(
                                            "Order not found"));

            System.out.println(requiredOrder);

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }

        // Task 5: Anonymous inner class

        Predicate<Order> anonymousRule =
                new Predicate<Order>() {

                    @Override
                    public boolean test(Order order) {
                        return order.getAmount() > 1000;
                    }
                };

        System.out.println("\nAnonymous Class");

        orders.stream()
                .filter(anonymousRule)
                .forEach(System.out::println);

        // Lambda expression

        Predicate<Order> lambdaRule =
                order -> order.getAmount() > 1000;

        System.out.println("\nLambda Expression");

        orders.stream()
                .filter(lambdaRule)
                .forEach(System.out::println);

        // Effectively final variable capture

        double minimumAmount = 2000;

        Predicate<Order> capturedRule =
                order -> order.getAmount() >= minimumAmount;

        System.out.println("\nEffectively Final");

        orders.stream()
                .filter(capturedRule)
                .forEach(System.out::println);

        // Combining captured rule with validOrder

        Predicate<Order> finalRule =
                OrderService.validOrder.and(capturedRule);

        System.out.println("\nValid Orders With Minimum Amount 2000");

        orders.stream()
                .filter(finalRule)
                .forEach(System.out::println);

        // Task 6: Test cases

        System.out.println("\nTest Cases");

        boolean[] expectedResults = {
                true, false, false, false, false,
                false, true, false, true, true
        };

        for (int i = 0; i < orders.size(); i++) {

            OrderService.testOrder(
                    orders.get(i), expectedResults[i]);
        }

        // Additional edge cases

        System.out.println("\nEdge Case Testing");

        // Null pincode

        OrderService.testOrder(
                new Order(201, "Test", 1000,
                        null, true, validDate, "UPI"),
                false
        );

        // Null coupon expiry

        OrderService.testOrder(
                new Order(202, "Test", 1000,
                        "600001", true, null, "UPI"),
                false
        );

        // Null payment mode

        OrderService.testOrder(
                new Order(203, "Test", 1000,
                        "600001", true, validDate, null),
                false
        );

        // Coupon expires today

        OrderService.testOrder(
                new Order(204, "Test", 1000,
                        "600001", true, LocalDate.now(), "UPI"),
                true
        );

        // Lowercase payment mode

        OrderService.testOrder(
                new Order(205, "Test", 1000,
                        "600001", true, validDate, "upi"),
                true
        );

        // Pincode containing alphabets

        OrderService.testOrder(
                new Order(206, "Test", 1000,
                        "ABC123", true, validDate, "UPI"),
                false
        );

        // Invalid numeric amount

        OrderService.testOrder(
                new Order(207, "Test", Double.NaN,
                        "600001", true, validDate, "UPI"),
                false
        );
    }
}