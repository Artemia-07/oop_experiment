public class LogisticsDeliveryRouter {
    public static void main(String[] args) {
        System.out.println("=== LOGISTICS DELIVERY ROUTER SYSTEM ===\n");

        ShippingMethod[] methods = {
            new StandardGroundShipping(),
            new ExpressAirShipping(),
            new DroneDelivery()
        };
        
        LogisticsManager manager = new LogisticsManager();
        
        // Test Case 1: Small, lightweight package within drone limits
        System.out.println("--- Test Case 1: Small Lightweight Package (Within Drone Limits) ---");
        Package smallPackage = new Package(0.3, 0.2, 0.1, 2.5);
        smallPackage.displayDimensions();
        ShippingMethod bestMethod = manager.findBestShippingMethod(smallPackage, 8.0, methods);
        
        System.out.println("\n");
        
        // Test Case 2: Heavy package (exceeds drone weight limit)
        System.out.println("--- Test Case 2: Heavy Package (Exceeds Drone Weight Limit) ---");
        Package heavyPackage = new Package(0.5, 0.4, 0.3, 7.5); 
        heavyPackage.displayDimensions();
        bestMethod = manager.findBestShippingMethod(heavyPackage, 5.0, methods);
        
        System.out.println("\n");
        
        // Test Case 3: Long distance (exceeds drone range)
        System.out.println("--- Test Case 3: Long Distance Package (Exceeds Drone Range) ---");
        Package mediumPackage = new Package(0.4, 0.3, 0.2, 3.0);
        mediumPackage.displayDimensions();
        bestMethod = manager.findBestShippingMethod(mediumPackage, 15.0, methods);
        
        System.out.println("\n");
        
        // Test Case 4: Large volume package
        System.out.println("--- Test Case 4: Large Volume Package ---");
        Package largePackage = new Package(1.0, 0.8, 0.6, 4.0); 
        largePackage.displayDimensions();
        bestMethod = manager.findBestShippingMethod(largePackage, 12.0, methods);
        
        System.out.println("\n");
        
        // Test Case 5: Edge case - exactly at drone limits
        System.out.println("--- Test Case 5: Edge Case - Exactly at Drone Limits ---");
        Package limitPackage = new Package(0.2, 0.2, 0.2, 5.0);
        limitPackage.displayDimensions();
        bestMethod = manager.findBestShippingMethod(limitPackage, 10.0, methods);
        
        System.out.println("\n");
        
        // Test Case 6: Compare all methods for a specific package
        System.out.println("--- Test Case 6: Detailed Comparison for Standard Package ---");
        Package standardPackage = new Package(0.5, 0.4, 0.3, 4.0);
        standardPackage.displayDimensions();
        
        System.out.println("\nEvaluating all methods for distance 7.5 km:");
        ShippingOption[] allOptions = manager.evaluateAllMethods(standardPackage, 7.5, methods);
        
        System.out.println("\n=== All Shipping Options ===");
        for (ShippingOption option : allOptions) {
            System.out.println(option);
        }

        System.out.println("\n=== Manual Cost Calculator ===");
        for (ShippingMethod method : methods) {
            try {
                double cost = method.calculateCost(standardPackage, 7.5);
                System.out.printf("%s: $%.2f\n", method.getMethodName(), cost);
            } catch (IllegalArgumentException e) {
                System.out.printf("%s: %s\n", method.getMethodName(), e.getMessage());
            }
        }
        
        // Test Case 7: Multiple packages demo
        System.out.println("\n=== Test Case 7: Multiple Package Scenarios ===");
        Package[] packages = {
            new Package(0.2, 0.2, 0.1, 1.0),   
            new Package(0.5, 0.5, 0.5, 3.0),   
            new Package(1.0, 1.0, 1.0, 8.0),   
            new Package(0.3, 0.2, 0.1, 4.5)    
        };
        
        double[] distances = {5.0, 8.0, 2.0, 12.0};
        
        for (int i = 0; i < packages.length; i++) {
            System.out.printf("\nPackage %d:\n", i+1);
            packages[i].displayDimensions();
            System.out.printf("Distance: %.1f km\n", distances[i]);
            ShippingMethod best = manager.findBestShippingMethod(packages[i], distances[i], methods);
            if (best != null) {
                System.out.println("Recommended: " + best.getMethodName());
            }
        }

        System.out.println("\n=== Exception Handling Demonstration ===");
        System.out.println("Trying to use DroneDelivery directly with invalid parameters:");
        
        DroneDelivery drone = new DroneDelivery();
        Package invalidPackage = new Package(0.1, 0.1, 0.1, 6.0);
        
        try {
            drone.calculateCost(invalidPackage, 5.0);
        } catch (IllegalArgumentException e) {
            System.out.println("✓ Exception caught gracefully: " + e.getMessage());
        }
        
        try {
            drone.calculateCost(smallPackage, 12.0);
        } catch (IllegalArgumentException e) {
            System.out.println("✓ Exception caught gracefully: " + e.getMessage());
        }
        
        System.out.println("\n=== Cost Comparison Summary ===");
        System.out.println("Formula Summary:");
        System.out.println("• Standard Ground: (weight × distance × 0.05) + (volume × 0.01)");
        System.out.println("• Express Air: (weight × distance × 0.15) + $20 flat fee");
        System.out.println("• Drone Delivery: weight × distance × 0.25 (weight ≤ 5kg, distance ≤ 10km)");
    }
}
