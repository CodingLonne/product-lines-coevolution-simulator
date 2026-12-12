package coevolution.life.genetics;

import java.util.Random;
import coevolution.CentralConfig;

public class Genome {
	private static final Random random = new Random();
	private final CentralConfig config;
	public Genome(CentralConfig config) {
		this.config = config;
	}
	
	public Genome clone() {
		return new Genome(this.config);
	}
	
	public Genome getMutatedClone() {
		return new Genome(this.config);
	}
	
	public static Genome getDefault(CentralConfig config) {
		return new Genome(config);
	}
	
	private static Random getRandom() {
		return random;
	}
	
	private CentralConfig getConfig() {
		return config;
	}
}