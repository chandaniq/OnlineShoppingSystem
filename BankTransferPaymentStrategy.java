public class BankTransferPaymentStrategy implements PaymentStrategy {
    private final String accountNumber;
    private final String ifscCode;
    private final String accountHolder;

    public BankTransferPaymentStrategy(String accountNumber, String ifscCode, String accountHolder) {
        this.accountNumber = accountNumber;
        this.ifscCode = ifscCode;
        this.accountHolder = accountHolder;
    }

    @Override
    public boolean pay(double amount) {
        // Simulate bank transfer payment processing
        System.out.println("Processing bank transfer of $" + amount + " from account: " + accountNumber);
        return true;
    }
}

