import javafx.beans.property.DoubleProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;

public class CentralConfig {
    private IntegerProperty foodRequiredPerReproductionProperty;

    public CentralConfig() {
        this.foodRequiredPerReproductionProperty = new SimpleIntegerProperty(1);
    }

    public int getFoodRequiredPerReproduction() {
        return foodRequiredPerReproductionProperty.get();
    }

    public void setFoodRequiredPerReproduction(int foodRequiredPerReproduction) {
        foodRequiredPerReproductionProperty.set(foodRequiredPerReproduction);
    }

    public IntegerProperty foodRequiredPerReproductionProperty() {
        return foodRequiredPerReproductionProperty;
    }
}
