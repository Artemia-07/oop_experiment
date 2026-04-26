public class ECommercePaymentSystem {
    public static void main(String[] args) {
        System.out.println("=== E-Commerce Payment Gateway Demo ===\n");

        ShoppingCart cart = new ShoppingCart();

        System.out.println("--- Adding Items to Cart ---");
        cart.addItem(new Item("Laptop", 1200.00, 1));
        cart.addItem(new Item("Mouse", 25.99, 2));
        cart.addItem(new Item("Keyboard", 75.50, 1));
        cart.addItem(new Item("USB Cable", 12.99, 3));

        cart.displayCart();
        
        // Test different payment methods (Strategy pattern)
        
        // 1. Credit Card Payment
        System.out.println("\n--- Test 1: Credit Card Payment ---");
        PaymentProcessor creditCard = new CreditCardPayment("1234567890123456", "123");
        cart.checkout(creditCard);
        
        System.out.println("\n--- Re-adding items for next test ---");
        cart.addItem(new Item("Laptop", 1200.00, 1));
        cart.addItem(new Item("Mouse", 25.99, 2));
        cart.displayCart();
        
        // 2. PayPal Payment
        System.out.println("\n--- Test 2: PayPal Payment ---");
        PaymentProcessor paypal = new PayPalPayment("customer@example.com");
        cart.checkout(paypal);
        
        // 3. Crypto Payment with invalid address
        System.out.println("\n--- Test 3: Crypto Payment (Invalid Address) ---");
        cart.addItem(new Item("Smartphone", 899.99, 1));
        cart.displayCart();
        PaymentProcessor cryptoInvalid = new CryptoPayment("1A2B3C4D5E"); // Too short
        cart.checkout(cryptoInvalid);
        
        // 4. Crypto Payment with valid address
        System.out.println("\n--- Test 4: Crypto Payment (Valid Address) ---");
        PaymentProcessor cryptoValid = new CryptoPayment("1A2B3C4D5E6F7G8H9I0J1K2L3M4N5O6P7Q8R"); // 34 chars
        cart.checkout(cryptoValid);
        
        // 5. Edge case: Credit Card with high amount
        System.out.println("\n--- Test 5: Credit Card (High Amount > $5000) ---");
        cart.addItem(new Item("Premium Package", 6000.00, 1));
        cart.displayCart();
        PaymentProcessor creditCardHigh = new CreditCardPayment("9876543210987654", "456");
        cart.checkout(creditCardHigh);
        
        // Demonstrate Strategy pattern flexibility
        System.out.println("\n=== Demonstrating Strategy Pattern ===");
        System.out.println("The same ShoppingCart can use different payment strategies:");
        System.out.println("• CreditCardPayment - validates amount < $5000");
        System.out.println("• PayPalPayment - validates email format");
        System.out.println("• CryptoPayment - validates wallet address length");
        System.out.println("\nThis allows easy addition of new payment methods without modifying ShoppingCart!");
    }
}
