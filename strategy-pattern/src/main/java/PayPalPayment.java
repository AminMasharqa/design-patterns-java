/**
 * CONCRETE STRATEGY B: PayPal Payment
 * =====================================
 * Another algorithm that fulfills the SAME contract differently.
 *
 * KEY INSIGHT: CreditCardPayment and PayPalPayment are INTERCHANGEABLE
 * from the ShoppingCart's perspective. This is polymorphism in action!
 *
 * The ShoppingCart calls pay(amount) — it doesn't care whether that
 * triggers a card charge, a PayPal redirect, or a crypto transfer.
 */
public class PayPalPayment implements PaymentStrategy {

    private final String email;
    private final String password;  // In real life: OAuth token, never raw password

    public PayPalPayment(String email, String password) {
        this.email = email;
        this.password = password;
    }

    @Override
    public boolean pay(double amount) {
        // In real life: OAuth flow → PayPal API → redirect → callback
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║       🅿️  PAYPAL PAYMENT                ║");
        System.out.println("╠══════════════════════════════════════════╣");
        System.out.printf("║  Account: %-30s ║%n", email);
        System.out.printf("║  Amount:  $%-29.2f ║%n", amount);
        System.out.println("║  Status:  ✅ APPROVED                    ║");
        System.out.println("╚══════════════════════════════════════════╝");
        return true;
    }

    @Override
    public String getPaymentMethodName() {
        return "PayPal";
    }
}
