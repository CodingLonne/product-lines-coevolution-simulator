package coevolution.life;

public class Creature {
    private void eatPrey(Creature prey) {
    	original(prey);
    	this.setFoodEatenToday(this.getFoodEatenToday() + prey.getFoodEatenToday());
    }
}
