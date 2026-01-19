package assignment11;


/**
 * Write a description of class Rice here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Rice extends Crop implements Transportable {
    public Rice(double landArea) {
        super("Rice", "Monsoon", landArea);
    }

    @Override
    public double calculateYield() {
        return getLandArea() * 5000;
    }

    @Override
    public double calculateWaterRequirement() {
        return getLandArea() * 15000000;
    }

    @Override
    public double calculateTransportCost() {
        return calculateYield() * 5;
    }

    @Override
    public String getTransportMethod() {
        return "Tractor/Truck";
    }
}
