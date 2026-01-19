package assignment11;


/**
 * Write a description of class Wheat here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Wheat extends Crop implements Transportable {
    public Wheat(double landArea) {
        super("Wheat", "Winter", landArea);
    }

    @Override
    public double calculateYield() {
        return getLandArea() * 3500;
    }

    @Override
    public double calculateWaterRequirement() {
        return getLandArea() * 5000000;
    }

    @Override
    public double calculateTransportCost() {
        return calculateYield() * 4;
    }

    @Override
    public String getTransportMethod() {
        return "Tractor/Truck";
    }
}