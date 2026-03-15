/**
 * CONCRETE STRATEGY C: Cryptocurrency Payment
 * =============================================
 * SOLID Principle: Open/Closed Principle (OCP)
 *
 * We added this THIRD payment method WITHOUT modifying:
 *   - PaymentStrategy interface  ← unchanged
 *   - ShoppingCart               ← unchanged
 *   - CreditCardPayment          ← unchanged
 *   - PayPalPayment              ← unchanged
 *
 * This is the power of Strategy Pattern:
 * "Open for extension, closed for modification"
 *
 * Tomorrow if we need ApplePay, GooglePay, BankTransfer...
 * just create a new class implementing PaymentStrategy. Done!
 */
public class CryptoPayment implements PaymentStrategy {

    private final String walletAddress;
    private final String coinType;

    public CryptoPayment(String walletAddress, String coinType) {
        this.walletAddress = walletAddress;
        this.coinType = coinType;
    }

    @Override
    public boolean pay(double amount) {
        // In real life: Web3 API → sign transaction → broadcast to blockchain
        String maskedWallet = walletAddress.substring(0, 6) + "..."
                + walletAddress.substring(walletAddress.length() - 4);
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║       ₿  CRYPTO PAYMENT                 ║");
        System.out.println("╠══════════════════════════════════════════╣");
        System.out.printf("║  Wallet:  %-30s ║%n", maskedWallet);
        System.out.printf("║  Coin:    %-30s ║%n", coinType);
        System.out.printf("║  Amount:  $%-29.2f ║%n", amount);
        System.out.println("║  Status:  ✅ CONFIRMED (3 blocks)        ║");
        System.out.println("╚══════════════════════════════════════════╝");
        return true;
    }

    @Override
    public String getPaymentMethodName() {
        return "Crypto (" + coinType + ")";
    }
}
