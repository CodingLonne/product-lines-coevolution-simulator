package coevolution.environment;

public class Food extends Entity {
    private final double energy;
    private int expirationTime;

    public Food(World world, double x, double y, double energy, int expirationTime) {
        super(world, x, y, 4);
        this.energy = energy;
        this.expirationTime = expirationTime;
    }

    public double getEnergy() { return energy; }
    public int getExpirationTime() { return expirationTime; }
    public void setExpirationTime(int newExpirationTime) { expirationTime = newExpirationTime; }
}