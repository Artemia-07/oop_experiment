public class PayPalPayment implements PaymentProcessor {
    private String email;
    
    public PayPalPayment(String email) {
        this.email = email;
    }
    
    @Override
    public boolean processPayment(double amount) {
        System.out.println("Processing PayPal payment...");
        System.out.println("Email: " + email);
        System.out.println("Amount: $" + amount);
        
        // Simulate success if email contains "@" symbol
        if (email != null && email.contains("@")) {
            System.out.println("✓ PayPal payment approved!");
            return true;
        } else {
            System.out.println("✗ PayPal payment declined: Invalid email address");
            return false;
        }
    }
    
    @Override
    public String getPaymentMethodName() {
        return "PayPal";
    }
}
