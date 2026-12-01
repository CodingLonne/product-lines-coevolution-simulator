package coevolution;

import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;

public class CentralConfig {
	private DoubleProperty defaultSenseProperty;
	private DoubleProperty senseCostPerUnitProperty;
	
	public CentralConfig() {
	    this.defaultSenseProperty = new SimpleDoubleProperty(200);
	    this.senseCostPerUnitProperty = new SimpleDoubleProperty(0.005);
	}

	public double getDefaultSense() {
	    return defaultSenseProperty.get();
	}

	public void setDefaultSense(double defaultSense) {
	    defaultSenseProperty.set(defaultSense);
	}

	public DoubleProperty defaultSenseProperty() {
	    return defaultSenseProperty;
	}
	
	public double getSenseCostPerUnit() {
	    return senseCostPerUnitProperty.get();
	}

	public void setSenseCostPerUnit(double senseCostPerUnit) {
	    senseCostPerUnitProperty.set(senseCostPerUnit);
	}

	public DoubleProperty senseCostPerUnitProperty() {
	    return senseCostPerUnitProperty;
	}
}
