package coevolution.life;

import java.util.ArrayList;

import coevolution.environment.World;
import jdk.jshell.spi.ExecutionControl.NotImplementedException;

public class Creature {
	private void fallAsleepSafely() {
		original();
		birthPotentialChildren();
	}
	
	private int getLitterSize() {
		int foodPerReproduction = getWorld().getConfig().getFoodRequiredPerReproduction();
		if (foodPerReproduction == 0) return original();
		else return Math.min(original(), getFoodEatenToday()/foodPerReproduction);
	}
	
	private Creature makeChild() {
		int foodPerReproduction = getWorld().getConfig().getFoodRequiredPerReproduction();
		setFoodEatenToday(getFoodEatenToday()-foodPerReproduction);
		return original();
	}
	
}
