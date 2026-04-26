public class CreditCardPayment implements PaymentProcessor {
    private String cardNumber;
    private String cvv;
    
    public CreditCardPayment(String cardNumber, String cvv) {
        this.cardNumber = cardNumber;
        this.cvv = cvv;
    }
    
    @Override
    public boolean processPayment(double amount) {
        System.out.println("Processing Credit Card payment...");
        System.out.println("Card Number: " + maskCardNumber(cardNumber));
        System.out.println("Amount: $" + amount);
        
        // Simulate successful transaction if amount is less than $5000
        if (amount < 5000) {
            System.out.println("✓ Credit Card payment approved!");
            return true;
        } else {
            System.out.println("✗ Credit Card payment declined: Amount exceeds $5000 limit");
            return false;
        }
    }
    
    private String maskCardNumber(String cardNumber) {
        if (cardNumber.length() > 4) {
            return "****-****-****-" + cardNumber.substring(cardNumber.length() - 4);
        }
        return "****";
    }
    
    @Override
    public String getPaymentMethodName() {
        return "Credit Card";
    }
}
