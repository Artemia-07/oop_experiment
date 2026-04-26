public class StandardGroundShipping implements ShippingMethod {
    private static final double WEIGHT_RATE = 0.05;
    private static final double VOLUME_RATE = 0.01;
    
    @Override
    public double calculateCost(Deliverable item, double distance) {
        double weightCost = item.getWeight() * distance * WEIGHT_RATE;
        double volumeCost = item.getVolume() * VOLUME_RATE;
        double totalCost = weightCost + volumeCost;
        
        System.out.printf("  Weight cost: $%.2f (%.2fkg * %.1fkm * %.2f)\n", 
                         weightCost, item.getWeight(), distance, WEIGHT_RATE);
        System.out.printf("  Volume cost: $%.2f (%.3fm³ * %.2f)\n", 
                         volumeCost, item.getVolume(), VOLUME_RATE);
        
        return totalCost;
    }
    
    @Override
    public String getMethodName() {
        return "Standard Ground Shipping";
    }
}
