public interface ShippingMethod {
    double calculateCost(Deliverable item, double distance) throws IllegalArgumentException;
    String getMethodName();
}
