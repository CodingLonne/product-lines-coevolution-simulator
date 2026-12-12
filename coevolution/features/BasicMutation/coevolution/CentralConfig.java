package coevolution;

public class CentralConfig {
	private DoubleProperty maxContinuousMutationProperty;
	
	public CentralConfig() {
	    this.maxContinuousMutationProperty = new SimpleDoubleProperty(0.1);
	}

	public double getMaxContinuousMutation() {
	    return maxContinuousMutationProperty.get();
	}

	public void setMaxContinuousMutation(double maxContinuousMutation) {
	    maxContinuousMutationProperty.set(maxContinuousMutation);
	}

	public DoubleProperty maxContinuousMutationProperty() {
	    return maxContinuousMutationProperty;
	}
}
