package coevolution;

import javafx.beans.property.DoubleProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;

public class CentralConfig {
    private IntegerProperty maxLitterSizeProperty;
    public CentralConfig() {
    	this.maxLitterSizeProperty = new SimpleIntegerProperty(1);
    }
    
    public int getMaxLitterSize() {
    	return maxLitterSizeProperty.get();
    }
    
    public void setMaxLitterSize(int maxLitterSize) {
    	maxLitterSizeProperty.set(maxLitterSize);
    }
    
    public IntegerProperty maxLitterSizeProperty() {
    	return maxLitterSizeProperty;
    }
}
