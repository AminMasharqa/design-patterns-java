/**
 * STRATEGY INTERFACE
 * ==================
 * This is the heart of the Strategy Pattern.
 * It defines the contract that ALL payment strategies must follow.
 *
 * KEY PRINCIPLE: "Program to an interface, not an implementation"
 * - The ShoppingCart (Context) only knows about this interface
 * - It never knows about CreditCard, PayPal, or Crypto directly
 * - This enables runtime swapping of algorithms (strategies)
 *
 * SOLID Principle: Interface Segregation (ISP)
 * - This interface has ONE method → single responsibility for payment behavior
 */
public interface PaymentStrategy {

    /**
     * Execute a payment of the given amount.
     *
     * @param amount the amount to charge
     * @return true if payment succeeded, false otherwise
     */
    boolean pay(double amount);

    /**
     * Get the display name of this payment method.
     * (Useful for logging, UI display, etc.)
     */
    String getPaymentMethodName();
}
