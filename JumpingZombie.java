public class JumpingZombie extends Zombie {

    public JumpingZombie(int health, int level) {
        super(health, level);
    }

    @Override
    public void heal() {
        double healRate = switch (level) {
            case 1 -> 0.3;
            case 2 -> 0.4;
            case 3 -> 0.5;
            default -> 0.2;
        };
        health += (int) (health * healRate);
    }

    @Override
    public void destroyed() {
        health -= (int) (health * 0.1);
        if (health < 0) health = 0;
    }

    @Override
    public String getZombieInfo() {
        return "Jumping Zombie Data =" + super.getZombieInfo();
    }
}
