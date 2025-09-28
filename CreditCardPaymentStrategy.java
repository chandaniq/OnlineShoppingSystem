public class CreditCardPaymentStrategy implements PaymentStrategy {
    private final String cardNumber;
    private final String cardHolder;
    private final String expiry;
    private final String cvv;

    public CreditCardPaymentStrategy(String cardNumber, String cardHolder, String expiry, String cvv) {
        this.cardNumber = cardNumber;
        this.cardHolder = cardHolder;
        this.expiry = expiry;
        this.cvv = cvv;
    }

    @Override
    public boolean pay(double amount) {
        // Simulate credit card payment processing
        System.out.println("Processing credit card payment of $" + amount + " for card: " + cardNumber);
        return true;
    }
}
