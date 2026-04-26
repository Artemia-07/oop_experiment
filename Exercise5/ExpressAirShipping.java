public class ExpressAirShipping implements ShippingMethod {
    private static final double WEIGHT_RATE = 0.15;
    private static final double FLAT_FEE = 20.0;
    
    @Override
    public double calculateCost(Deliverable item, double distance) {
        double weightCost = item.getWeight() * distance * WEIGHT_RATE;
        double totalCost = weightCost + FLAT_FEE;
        
        System.out.printf("  Weight cost: $%.2f (%.2fkg * %.1fkm * %.2f)\n", 
                         weightCost, item.getWeight(), distance, WEIGHT_RATE);
        System.out.printf("  Flat fee: $%.2f\n", FLAT_FEE);
        
        return totalCost;
    }
    
    @Override
    public String getMethodName() {
        return "Express Air Shipping";
    }
}
