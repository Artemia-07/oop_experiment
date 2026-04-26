public class DroneDelivery implements ShippingMethod {
    private static final double WEIGHT_RATE = 0.25;
    private static final double MAX_WEIGHT = 5.0;  // kg
    private static final double MAX_DISTANCE = 10.0;  // km
    
    @Override
    public double calculateCost(Deliverable item, double distance) throws IllegalArgumentException {
        if (item.getWeight() > MAX_WEIGHT) {
            throw new IllegalArgumentException(
                String.format("Package weight %.2fkg exceeds drone maximum of %.1fkg", 
                             item.getWeight(), MAX_WEIGHT)
            );
        }

        if (distance > MAX_DISTANCE) {
            throw new IllegalArgumentException(
                String.format("Distance %.1fkm exceeds drone maximum range of %.1fkm", 
                             distance, MAX_DISTANCE)
            );
        }
        
        double totalCost = item.getWeight() * distance * WEIGHT_RATE;
        
        System.out.printf("  Drone cost: $%.2f (%.2fkg * %.1fkm * %.2f)\n", 
                         totalCost, item.getWeight(), distance, WEIGHT_RATE);
        
        return totalCost;
    }
    
    @Override
    public String getMethodName() {
        return "Drone Delivery";
    }
}
