package coevolution.life.genetics;

public class Genome {
	private double speed;
	public Genome(CentralConfig config) {
		this.speed = config.getDefaultSpeed();
	}
	
	public Genome clone() {
		Genome genome = original();
		genome.setSpeed(speed);
		return genome;
	}
	
	public Genome getMutatedClone() {
		Genome genome = original();
		genome.setSpeed(this.mutateContinuousGene(speed));
		return genome;
	}
	
	public double getSpeed() {
		return speed;
	}
	
	public void setSpeed(double speed) {
		this.speed = speed;
	}
}