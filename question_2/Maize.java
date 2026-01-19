package question_2;

public class Maize extends Crop implements Transportable {
    
    public Maize(double landArea) {
        super("Maize", "Year_round", landArea);
    }
    
    @Override
    public double calculateYield() {
        return landArea * 2.2;
    }
    
    @Override
    public double calculateWaterRequirement() {
        return landArea * 8000;
    }
    
    @Override
    public double calculateTransportCost() {
        return calculateYield() * 400;
    }
    
    @Override
    public String getTransportMethod() {
        return "Porters (Remote Villages)";
    }
}