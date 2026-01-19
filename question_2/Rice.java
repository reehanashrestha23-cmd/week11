package question_2;

public class Rice extends Crop implements Transportable {
    
    public Rice(double landArea) {
        super("Rice", "Monsoon", landArea);
    }
    
    @Override
    public double calculateYield() {
        return landArea * 3.5;
    }
    
    @Override
    public double calculateWaterRequirement() {
        return landArea * 25000;
    }
    
    @Override
    public double calculateTransportCost() {
        return calculateYield() * 500;
    }
    
    @Override
    public String getTransportMethod() {
        return "Tractor + Trailer (Rural Roads)";
    }
}