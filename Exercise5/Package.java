public class Package implements Deliverable {
    private double length;  // in meters
    private double width;   // in meters
    private double height;  // in meters
    private double weight;  // in kg
    
    public Package(double length, double width, double height, double weight) {
        this.length = length;
        this.width = width;
        this.height = height;
        this.weight = weight;
    }
    
    @Override
    public double getWeight() {
        return weight;
    }
    
    @Override
    public double getVolume() {
        return length * width * height;
    }
    
    public double getLength() {
        return length;
    }
    
    public double getWidth() {
        return width;
    }
    
    public double getHeight() {
        return height;
    }
    
    public void displayDimensions() {
        System.out.printf("Dimensions: %.2fm x %.2fm x %.2fm\n", length, width, height);
        System.out.printf("Volume: %.3f m³\n", getVolume());
        System.out.printf("Weight: %.2f kg\n", weight);
    }
}
