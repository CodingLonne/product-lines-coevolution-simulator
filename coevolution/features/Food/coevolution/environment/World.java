package coevolution.environment;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import coevolution.life.Creature;
import coevolution.life.Perception;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class World {
    private final ObservableList<Food> foods = FXCollections.observableArrayList();

    public ObservableList<Food> getFoods() { return foods; }

    public void spawnFood() {
        double[] p = getRandomPosition();
        int exp = randomFoodExpirationTime();
//      Testprint expirationtime is an expected number
//        System.out.print("expirationTime: ");
//        System.out.print(exp);
//        System.out.print("\n");
        
        foods.add(new Food(this, p[0], p[1], getConfig().getFoodEnergyValue(), exp));
    }

    public void removeFood(Food food) {
        foods.remove(food);
    }

    public void step() {
        original();
        if (foods.size() < this.getConfig().getMaxFoodSpawned() && Math.random() < this.getConfig().getFoodSpawnChancePerTick()) { spawnFood(); }
        List<Food> expiredFoods = new ArrayList<Food>();
        for (Food food : foods){
//        	testprint to see if food expiration is already at zero
//        	System.out.print("expiring in: ");
//            System.out.print(food.getExpirationTime());
//            System.out.print("\n");
        	food.setExpirationTime(food.getExpirationTime() - 1);
        	if (food.getExpirationTime() <= 0) { expiredFoods.add(food); }
        }
        for (Food food : expiredFoods) {
        	removeFood(food);
        }
    }
    
    public Perception perceive(Creature creature) {
		Perception perception = original(creature);
		perception.addFoods(foods);
		return perception;
	}
    
    private int randomFoodExpirationTime() {
    	int min = this.getConfig().getMinFoodExpirationTime();
    	int max = this.getConfig().getMaxFoodExpirationTime();
    	
    	Random r = new Random();
    	return r.nextInt(max-min) + min;    	
    }
}