public class ShippingOption {
    private ShippingMethod method;
    private double cost;
    private boolean isValid;
    private String errorMessage;
    
    public ShippingOption(ShippingMethod method, double cost, boolean isValid, String errorMessage) {
        this.method = method;
        this.cost = cost;
        this.isValid = isValid;
        this.errorMessage = errorMessage;
    }
    
    public ShippingMethod getMethod() {
        return method;
    }
    
    public double getCost() {
        return cost;
    }
    
    public boolean isValid() {
        return isValid;
    }
    
    public String getErrorMessage() {
        return errorMessage;
    }
    
    @Override
    public String toString() {
        if (isValid) {
            return String.format("%s: $%.2f", method.getMethodName(), cost);
        } else {
            return String.format("%s: INVALID - %s", method.getMethodName(), errorMessage);
        }
    }
}
