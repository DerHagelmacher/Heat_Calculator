package ch.iet_gibb.heatcalculator.model;

import ch.iet_gibb.heatcalculator.property.Property;

import java.util.List;

public interface InterfaceTank {
    String getTitle();
    List<Property> getProperties();
}
