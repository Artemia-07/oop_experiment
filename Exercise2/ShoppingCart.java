import java.util.List;
import java.util.ArrayList;

public class ShoppingCart {
    private List<Item> items;
    
    public ShoppingCart() {
        this.items = new ArrayList<>();
    }
    
    public void addItem(Item item) {
        items.add(item);
        System.out.println("Added: " + item.getName() + " x" + item.getQuantity());
    }
    
    public void removeItem(String itemName) {
        items.removeIf(item -> item.getName().equalsIgnoreCase(itemName));
        System.out.println("Removed: " + itemName);
    }
    
    public double calculateTotal() {
        double total = 0;
        for (Item item : items) {
            total += item.getTotalPrice();
        }
        return total;
    }
    
    public void displayCart() {
        if (items.isEmpty()) {
            System.out.println("Your cart is empty.");
            return;
        }
        
        System.out.println("\n=== Shopping Cart Contents ===");
        for (Item item : items) {
            System.out.println(item);
        }
        System.out.println("----------------------------");
        System.out.printf("Total: $%.2f\n", calculateTotal());
        System.out.println("============================");
    }
    
    // Checkout with dependency injection (Strategy pattern)
    public boolean checkout(PaymentProcessor paymentMethod) {
        double total = calculateTotal();
        
        if (total == 0) {
            System.out.println("Cannot checkout: Cart is empty!");
            return false;
        }
        
        System.out.println("\n=== Checkout Process ===");
        System.out.println("Payment Method: " + paymentMethod.getPaymentMethodName());
        System.out.println("Total Amount: $" + total);
        System.out.println("----------------------------");
        
        boolean success = paymentMethod.processPayment(total);
        
        if (success) {
            System.out.println("\n✓ Checkout completed successfully!");
            System.out.println("Thank you for your purchase!");
            items.clear(); // Clear cart after successful checkout
        } else {
            System.out.println("\n✗ Checkout failed. Please try another payment method.");
        }
        
        return success;
    }
}
