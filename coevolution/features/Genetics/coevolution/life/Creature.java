package coevolution.life;

import coevolution.life.genetics.Genome;

public class Creature {
	private Genome genome;
	
	public Creature(World world, double x, double y, double lookingAt) {
		this.genome = Genome.getDefault(world.getConfig());
		activateGenes(this.genome);
	}
	
	public Creature(World world, double x, double y, double lookingAt, Genome genome) {
		this(world, x, y, lookingAt);
		setGenome(genome);
	}
	
	private void activateGenes(Genome genome) {
	}
	
	public Genome getGenome() {
		return genome;
	}
	
	public void setGenome(Genome genome) {
		this.genome = genome;
		activateGenes(genome);
	}
	
	private Creature makeChild() {
		Creature child = original();
		child.setGenome(this.genome.getMutatedClone());
		return child;
	}
}