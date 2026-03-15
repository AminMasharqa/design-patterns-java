import java.util.ArrayList;
import java.util.List;

/**
 * CONTEXT CLASS: ShoppingCart
 * ============================
 * The Context is the class that USES the strategy. It:
 *
 * 1. Holds a REFERENCE to the Strategy interface (not a concrete class!)
 * 2. Delegates the payment work to whatever strategy is currently set
 * 3. Can SWAP strategies at runtime via setPaymentStrategy()
 *
 * KEY DESIGN DECISIONS:
 * ─────────────────────
 * ✅ COMPOSITION over INHERITANCE
 *    - ShoppingCart HAS-A PaymentStrategy (composition)
 *    - NOT: ShoppingCart IS-A CreditCardCart (inheritance)
 *    - This means we can change behavior at RUNTIME, not just compile-time
 *
 * ✅ DEPENDENCY INJECTION
 *    - Strategy is injected via constructor or setter
 *    - ShoppingCart never does: new CreditCardPayment() internally
 *    - This makes it testable (inject a mock strategy in unit tests!)
 *
 * ✅ SINGLE RESPONSIBILITY
 *    - ShoppingCart manages items and totals
 *    - Payment logic is fully delegated to the strategy
 *
 * WITHOUT STRATEGY PATTERN (the bad way):
 * ────────────────────────────────────────
 *   if (paymentType.equals("CREDIT_CARD")) {
 *       // 50 lines of credit card logic
 *   } else if (paymentType.equals("PAYPAL")) {
 *       // 50 lines of PayPal logic
 *   } else if (paymentType.equals("CRYPTO")) {
 *       // 50 lines of crypto logic
 *   }
 *   // Adding a new method = modifying this class = violating OCP!
 */
public class ShoppingCart {

    private final List<Item> items = new ArrayList<>();
    private PaymentStrategy paymentStrategy;  // ← THE strategy reference

    // --- Item management (not related to pattern, but makes the demo realistic) ---

    public void addItem(String name, double price) {
        items.add(new Item(name, price));
        System.out.printf("  🛒 Added: %-20s $%.2f%n", name, price);
    }

    public double getTotal() {
        return items.stream()
                .mapToDouble(Item::price)
                .sum();
    }

    // --- Strategy Pattern core methods ---

    /**
     * SETTER INJECTION: Change the payment strategy at runtime.
     * This is what makes Strategy Pattern powerful —
     * the algorithm can be swapped AFTER object creation.
     */
    public void setPaymentStrategy(PaymentStrategy strategy) {
        this.paymentStrategy = strategy;
        System.out.println("\n  📋 Payment method set to: " + strategy.getPaymentMethodName());
    }

    /**
     * DELEGATION: The checkout method delegates payment to the strategy.
     * Notice: this method has ZERO knowledge of HOW payment works.
     * It just calls pay() on whatever strategy is currently set.
     */
    public boolean checkout() {
        if (paymentStrategy == null) {
            System.out.println("  ⚠️  No payment method selected!");
            return false;
        }
        if (items.isEmpty()) {
            System.out.println("  ⚠️  Cart is empty!");
            return false;
        }

        double total = getTotal();
        System.out.printf("%n  💰 Cart Total: $%.2f%n", total);
        System.out.println("  ⏳ Processing payment...\n");

        // THIS IS THE KEY LINE — polymorphic dispatch!
        // At compile time: paymentStrategy.pay(total)
        // At runtime: could be CreditCard.pay() OR PayPal.pay() OR Crypto.pay()
        boolean success = paymentStrategy.pay(total);

        if (success) {
            System.out.println("\n  🎉 Order placed successfully!");
            items.clear();
        } else {
            System.out.println("\n  ❌ Payment failed. Please try another method.");
        }
        return success;
    }

    // Simple record for cart items (Java 16+)
    private record Item(String name, double price) {}
}
