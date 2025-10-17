public class WalkingZombie extends Zombie {

    public WalkingZombie(int health, int level) {
        super(health, level);
    }

    @Override
    public void heal() {
        double healRate = switch (level) {
            case 1 -> 0.2;
            case 2 -> 0.3;
            case 3 -> 0.4;
            default -> 0.1;
        };
        health += (int) (health * healRate);
    }

    @Override
    public void destroyed() {
        health -= (int) (health * 0.2);
        if (health < 0) health = 0;
    }

    @Override
    public String getZombieInfo() {
        return "Walking Zombie Data =" + super.getZombieInfo();
    }
}
