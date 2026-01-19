package assignment11;


/**
 * Write a description of class Maize here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Maize extends Crop implements Transportable {
    public Maize(double landArea) {
        super("Maize", "Year-round (Hill-friendly)", landArea);
    }

    @Override
    public double calculateYield() {
        return getLandArea() * 4000;
    }

    @Override
    public double calculateWaterRequirement() {
        return getLandArea() * 3000000;
    }

    @Override
    public double calculateTransportCost() {
        return calculateYield() * 8;
    }

    @Override
    public String getTransportMethod() {
        return "Head-load/Small vehicle";
    }
}