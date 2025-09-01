package ch.iet_gibb.heatcalculator.model;

import ch.iet_gibb.heatcalculator.property.Property;

import java.util.List;

/*
 * ein rechteckiger Wassertank, der von Tank erbt.
 */
public class SquareTank extends Tank {
    // Breite des Tanks
    Double width;
    // Höhe des Tanks
    Double height;



    public Double getWidth() {
        return width;
    }

    public void setWidth(Double width) {
        this.width = width;
    }

    public Double getHeight() {
        return height;
    }

    public void setHeight(Double height) {
        this.height = height;
    }

    /* Konstruktor von SquareTank
     * @param name
     * @param maxTemperature
     * @param requiredEnergyPerDay
     * @param width
     * @param height
     */
    public SquareTank(String name, Double height, Double requiredEnergyPerDay, Double width, Double maxTemperature) {
        this.maxTemperature = maxTemperature;
        this.name = name;
        this.requiredEnergyPerDay = requiredEnergyPerDay;
        this.width = width;
        this.height = height;
        this.liter = volumeCalculator(width, height);
    }
    public SquareTank() {
    }
    @Override
    public double volumeCalculator(double width, double height) {
        return width * width * height;
    }
    @Override
    public String toString() {
        return "Tank{" +
                "name='" + name + '\'' + '\n'+
                "requiredEnergyPerDay=" + requiredEnergyPerDay + '\n'+
                "maxTemperature=" + maxTemperature + '\n'+
                "liter=" + liter + '\n'+
                "storedEnergy=" + calculateStoredEnergy() + '\n'+
                "daysOfHeating=" + calculateDaysOfHeating() + '\n'+
                "width=" + width + '\n'+
                "height=" + height + '\n'+
                '}';
    }
    @Override
    public List<Property> getProperties() {
        List<Property> properties = super.getProperties();
        properties.add(new Property("Name", name));
        properties.add(new Property("Required Energy Per Day", requiredEnergyPerDay.toString()));
        properties.add(new Property("Max Temperature", maxTemperature.toString()));
        properties.add(new Property("Liter", liter.toString()));
        properties.add(new Property("Stored Energy", String.valueOf(calculateStoredEnergy())));
        properties.add(new Property("Days of Heating", String.valueOf(calculateDaysOfHeating())));
        properties.add(new Property("Width", width.toString()));
        properties.add(new Property("Height", height.toString()));
        return properties;
    }
    @Override
    public String getTitle() {
        return "Viereckiger Tank";
    }
}
