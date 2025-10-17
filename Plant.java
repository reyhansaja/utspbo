public class Plant {
    public void doDestroy(Object d) {
        if (d instanceof WalkingZombie wz) {
            wz.destroyed();
            if (wz.isDead()) {
                System.out.println("Walking Zombie kalah!");
            }
        } else if (d instanceof JumpingZombie jz) {
            jz.destroyed();
            if (jz.isDead()) {
                System.out.println("Jumping Zombie kalah!");
            }
        } else if (d instanceof Barrier b) {
            b.destroyed();
            if (b.isDestroyed()) {
                System.out.println("Barrier hancur!");
            }
        }
    }
}
