package coevolution.environment;

import coevolution.CentralConfig;
import coevolution.life.Creature;
import coevolution.life.Perception;
import java.util.ArrayList;
import java.util.List;

public class World {
	public Creature makeChildFor(Creature parent) {
		Creature child = this.spawnCreatureAt(parent.getX(), parent.getY(), 
				getConfig().getDefaultRadius(), getConfig().getDefaultSpeed(), parent.getLookingAt());
		return child;
	}
}
