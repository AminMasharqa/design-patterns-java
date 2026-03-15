/**
 * ╔═══════════════════════════════════════════════════════════════╗
 * ║           STRATEGY DESIGN PATTERN — FULL DEMO                ║
 * ║                                                               ║
 * ║  Author:  Masharqa Software House                             ║
 * ║  Pattern: Strategy (GoF Behavioral Pattern)                   ║
 * ║  Intent:  Define a family of algorithms, encapsulate each,    ║
 * ║           and make them interchangeable.                      ║
 * ╚═══════════════════════════════════════════════════════════════╝
 *
 * WHEN TO USE STRATEGY PATTERN:
 * ─────────────────────────────
 * 1. You have multiple algorithms for a task (sorting, payment, compression...)
 * 2. You want to swap algorithms at RUNTIME (not compile-time)
 * 3. You want to avoid giant if/else or switch blocks
 * 4. You want new algorithms WITHOUT modifying existing code (OCP)
 * 5. You need different variants of an algorithm (e.g. tax calculation per country)
 *
 * REAL-WORLD EXAMPLES:
 * ────────────────────
 * • Java: Comparator<T> → passed to Collections.sort() — that's Strategy!
 * • Spring Boot: AuthenticationProvider → multiple auth strategies
 * • React: different rendering strategies based on device
 * • Java Streams: .sorted(Comparator.comparing(...)) — strategy injection
 *
 * PARTICIPANTS:
 * ─────────────
 * • Strategy (PaymentStrategy)          → Interface defining the algorithm
 * • ConcreteStrategy (CreditCard, etc.) → Specific algorithm implementation
 * • Context (ShoppingCart)              → Uses a strategy, delegates work to it
 */
public class Main {

    public static void main(String[] args) {

        System.out.println("═".repeat(60));
        System.out.println("  STRATEGY PATTERN DEMO — Payment Processing System");
        System.out.println("═".repeat(60));

        // ─────────────────────────────────────────────────────────
        // SCENARIO 1: Pay with Credit Card
        // ─────────────────────────────────────────────────────────
        System.out.println("\n" + "─".repeat(60));
        System.out.println("  SCENARIO 1: Credit Card Payment");
        System.out.println("─".repeat(60));

        ShoppingCart cart = new ShoppingCart();
        cart.addItem("MacBook Pro M4", 2499.99);
        cart.addItem("USB-C Hub", 49.99);

        // Inject the Credit Card strategy
        PaymentStrategy creditCard = new CreditCardPayment(
                "4532015112830366", "Amin Masharqa", "123", "12/27"
        );
        cart.setPaymentStrategy(creditCard);
        cart.checkout();

        // ─────────────────────────────────────────────────────────
        // SCENARIO 2: Pay with PayPal
        // ─────────────────────────────────────────────────────────
        System.out.println("\n" + "─".repeat(60));
        System.out.println("  SCENARIO 2: PayPal Payment");
        System.out.println("─".repeat(60));

        cart.addItem("Mechanical Keyboard", 159.99);
        cart.addItem("Mouse Pad XL", 29.99);

        // SWAP strategy at runtime — no code changes needed!
        PaymentStrategy paypal = new PayPalPayment(
                "amin@masharqa.com", "oauth_token_xxx"
        );
        cart.setPaymentStrategy(paypal);
        cart.checkout();

        // ─────────────────────────────────────────────────────────
        // SCENARIO 3: Pay with Cryptocurrency
        // ─────────────────────────────────────────────────────────
        System.out.println("\n" + "─".repeat(60));
        System.out.println("  SCENARIO 3: Crypto Payment");
        System.out.println("─".repeat(60));

        cart.addItem("4K Monitor", 799.99);

        // SWAP again — same cart, different strategy
        PaymentStrategy crypto = new CryptoPayment(
                "0x742d35Cc6634C0532925a3b844Bc9e7595f2bD18", "Ethereum"
        );
        cart.setPaymentStrategy(crypto);
        cart.checkout();

        // ─────────────────────────────────────────────────────────
        // SCENARIO 4: Edge case — no payment method
        // ─────────────────────────────────────────────────────────
        System.out.println("\n" + "─".repeat(60));
        System.out.println("  SCENARIO 4: Edge Case — No Strategy Set");
        System.out.println("─".repeat(60));

        ShoppingCart emptyStrategyCart = new ShoppingCart();
        emptyStrategyCart.addItem("Headphones", 199.99);
        emptyStrategyCart.checkout();  // Should warn: no payment method

        // ─────────────────────────────────────────────────────────
        // KEY TAKEAWAYS
        // ─────────────────────────────────────────────────────────
        System.out.println("\n" + "═".repeat(60));
        System.out.println("  KEY TAKEAWAYS");
        System.out.println("═".repeat(60));
        System.out.println("""
          1. The ShoppingCart NEVER knew about credit cards, PayPal, or crypto
          2. We swapped payment methods at RUNTIME with setPaymentStrategy()
          3. Adding a new method (e.g., ApplePay) requires ZERO changes to ShoppingCart
          4. Each strategy is independently testable and maintainable
          5. This eliminates the need for if/else chains in checkout()
        """);
        System.out.println("  Compare to Java's built-in Strategy usage:");
        System.out.println("    • Comparator<T>      → sorting strategy");
        System.out.println("    • Runnable/Callable   → execution strategy");
        System.out.println("    • javax.servlet.Filter → filtering strategy");
        System.out.println("═".repeat(60));
    }
}
