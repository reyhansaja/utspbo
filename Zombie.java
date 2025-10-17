public abstract class Zombie {
    protected int health;
    protected int level;

    public Zombie(int health, int level) {
        this.health = health;
        this.level = level;
    }

    public abstract void heal();
    public abstract void destroyed();

    public String getZombieInfo() {
        return "\nHealth = " + health + "\nLevel = " + level;
    }

    public boolean isDead() {
        return health <= 0;
    }
}
