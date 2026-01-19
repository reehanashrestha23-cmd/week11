package question_2;

public class FarmManagementCalculator {
    public static void main(String[] args) {
        Crop[] farmCrops = new Crop[3];
        
        farmCrops[0] = new Rice(2.0);
        farmCrops[1] = new Wheat(1.5);
        farmCrops[2] = new Maize(1.0);
        
        System.out.println("=== Small-Scale Nepali Farm Management ===");
        System.out.println("Total Land Area: 4.5 hectares");
        System.out.println();
        
        double totalYield = 0;
        double totalWaterRequirement = 0;
        double totalTransportCost = 0;
        
        for (Crop crop : farmCrops) {
            crop.displayCropInfo();
            
            if (crop instanceof Transportable) {
                Transportable transportable = (Transportable) crop;
                System.out.println("Transport Method: " + transportable.getTransportMethod());
                System.out.println("Transport Cost: NPR " + transportable.calculateTransportCost());
                totalTransportCost += transportable.calculateTransportCost();
            }
            
            totalYield += crop.calculateYield();
            totalWaterRequirement += crop.calculateWaterRequirement();
            System.out.println("==========================");
        }
        
        System.out.println("=== Farm Summary ===");
        System.out.println("Total Expected Yield: " + totalYield + " tons");
        System.out.println("Total Water Requirement: " + totalWaterRequirement + " liters");
        System.out.println("Total Transport Cost: NPR " + totalTransportCost);
        System.out.println("Average Yield per Hectare: " + (totalYield / 4.5) + " tons");
        
        System.out.println("\n=== Recommendations ===");
        if (totalWaterRequirement > 100000) {
            System.out.println("Consider water conservation techniques");
        }
        if (totalTransportCost > 5000) {
            System.out.println("Explore local market options to reduce transport costs");
        }
        System.out.println("Crop rotation recommended for soil health");
    }
}
