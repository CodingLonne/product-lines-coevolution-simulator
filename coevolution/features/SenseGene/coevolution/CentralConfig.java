package coevolution;

import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;

public class CentralConfig {
	private DoubleProperty defaultSenseProperty;
	public CentralConfig() {
	    this.defaultSenseProperty = new SimpleDoubleProperty(200);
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
}
