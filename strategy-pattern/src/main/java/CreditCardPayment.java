/**
 * CONCRETE STRATEGY A: Credit Card Payment
 * ==========================================
 * Each concrete strategy encapsulates a SPECIFIC ALGORITHM.
 *
 * Notice:
 * - It implements PaymentStrategy (the contract)
 * - It has its OWN state (cardNumber, cardHolder, cvv)
 * - The pay() logic is completely self-contained
 * - The ShoppingCart doesn't know ANY of these details
 *
 * SOLID Principle: Single Responsibility (SRP)
 * - This class ONLY knows how to process credit card payments
 * - Validation, formatting, API calls → all encapsulated here
 */
public class CreditCardPayment implements PaymentStrategy {

    private final String cardNumber;
    private final String cardHolder;
    private final String cvv;
    private final String expiryDate;

    public CreditCardPayment(String cardNumber, String cardHolder, String cvv, String expiryDate) {
        this.cardNumber = cardNumber;
        this.cardHolder = cardHolder;
        this.cvv = cvv;
        this.expiryDate = expiryDate;
    }

    @Override
    public boolean pay(double amount) {
        // In real life: call Stripe/Square API, handle 3D Secure, etc.
        String maskedCard = "****-****-****-" + cardNumber.substring(cardNumber.length() - 4);
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║       💳 CREDIT CARD PAYMENT            ║");
        System.out.println("╠══════════════════════════════════════════╣");
        System.out.printf("║  Card:    %-30s ║%n", maskedCard);
        System.out.printf("║  Holder:  %-30s ║%n", cardHolder);
        System.out.printf("║  Expiry:  %-30s ║%n", expiryDate);
        System.out.printf("║  Amount:  $%-29.2f ║%n", amount);
        System.out.println("║  Status:  ✅ APPROVED                    ║");
        System.out.println("╚══════════════════════════════════════════╝");
        return true;
    }

    @Override
    public String getPaymentMethodName() {
        return "Credit Card";
    }
}
