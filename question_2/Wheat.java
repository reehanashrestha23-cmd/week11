package question_2;

public class Wheat extends Crop implements Transportable {
    
    public Wheat(double landArea) {
        super("Wheat", "Winter", landArea);
    }
    
    @Override
    public double calculateYield() {
        return landArea * 2.8;
    }
    
    @Override
    public double calculateWaterRequirement() {
        return landArea * 15000;
    }
    
    @Override
    public double calculateTransportCost() {
        return calculateYield() * 450;
    }
    
    @Override
    public String getTransportMethod() {
        return "Bullock Cart (Mountain Terrain)";
    }
}