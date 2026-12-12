package coevolution.life;

import java.util.ArrayList;

import coevolution.environment.World;

public class Creature {
	private void birthPotentialChildren() {
		int childAmount = this.getLitterSize();
		ArrayList<Creature> children = new ArrayList<Creature>();
		for (int i = 0; i < childAmount; i++) {
			Creature child = makeChild();
			children.add(child);
		}
	}
	
	private Creature makeChild() {
		Creature child = getWorld().spawnCreatureAt(this.getX(), this.getY(), this.getLookingAt());
		child.setEnergy(0);
		return child;
	}
}
