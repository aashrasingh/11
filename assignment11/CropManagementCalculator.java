package assignment11;


/**
 * Write a description of class CropManagementCalculator here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class CropManagementCalculator {
    public static void main(String[] args) {
        Crop riceFarm = new Rice(0.5);
        Crop wheatFarm = new Wheat(0.2);
        Crop maizeFarm = new Maize(0.3);

        displayFarmDetails(riceFarm);
        displayFarmDetails(wheatFarm);
        displayFarmDetails(maizeFarm);
    }

    public static void displayFarmDetails(Crop crop) {
        crop.displayCropInfo();
        System.out.println("Estimated Yield: " + crop.calculateYield() + " kg");
        System.out.println("Estimated Water Requirement: " + crop.calculateWaterRequirement() + " liters");

        if (crop instanceof Transportable) {
            Transportable transportableCrop = (Transportable) crop;
            System.out.println("Suggested Transport Method: " + transportableCrop.getTransportMethod());
            System.out.println("Estimated Transport Cost: NPR " + transportableCrop.calculateTransportCost());
        }
    }
}