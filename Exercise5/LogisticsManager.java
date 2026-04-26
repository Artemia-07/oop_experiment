import java.util.ArrayList;
import java.util.List;
public class LogisticsManager {
    public ShippingMethod findBestShippingMethod(Deliverable item, double distance, ShippingMethod[] methods) {
        List<ShippingOption> validOptions = new ArrayList<>();
        
        System.out.println("\n=== Evaluating Shipping Options ===");
        System.out.printf("Package Weight: %.2f kg | Distance: %.1f km\n", item.getWeight(), distance);
        System.out.println("Package Volume: " + String.format("%.3f", item.getVolume()) + " m³");
        System.out.println();

        for (ShippingMethod method : methods) {
            System.out.println("Evaluating: " + method.getMethodName());
            
            try {
                double cost = method.calculateCost(item, distance);
                validOptions.add(new ShippingOption(method, cost, true, null));
                System.out.printf("  ✓ Valid! Cost: $%.2f\n\n", cost);
                
            } catch (IllegalArgumentException e) {
                validOptions.add(new ShippingOption(method, 0, false, e.getMessage()));
                System.out.println("  ✗ Invalid: " + e.getMessage() + "\n");
            }
        }

        ShippingOption bestOption = null;
        for (ShippingOption option : validOptions) {
            if (option.isValid()) {
                if (bestOption == null || option.getCost() < bestOption.getCost()) {
                    bestOption = option;
                }
            }
        }

        System.out.println("=== Results ===");
        if (bestOption != null) {
            System.out.println("✓ Most cost-effective valid shipping method:");
            System.out.println("  " + bestOption.getMethod().getMethodName());
            System.out.printf("  Total Cost: $%.2f\n", bestOption.getCost());
            return bestOption.getMethod();
        } else {
            System.out.println("✗ No valid shipping methods found for this package and distance!");
            return null;
        }
    }
    
    //Alternative Method
    public ShippingOption[] evaluateAllMethods(Deliverable item, double distance, ShippingMethod[] methods) {
        ShippingOption[] options = new ShippingOption[methods.length];
        
        for (int i = 0; i < methods.length; i++) {
            try {
                double cost = methods[i].calculateCost(item, distance);
                options[i] = new ShippingOption(methods[i], cost, true, null);
            } catch (IllegalArgumentException e) {
                options[i] = new ShippingOption(methods[i], 0, false, e.getMessage());
            }
        }
        
        return options;
    }
}
