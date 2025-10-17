public class Tester {
    public static void main(String[] args) {
        WalkingZombie wz = new WalkingZombie(100, 1);
        JumpingZombie jz = new JumpingZombie(100, 2);
        Barrier b = new Barrier(100);
        Plant p = new Plant();

        System.out.println("=== GAME DIMULAI ===");
        System.out.println(wz.getZombieInfo());
        System.out.println(jz.getZombieInfo());
        System.out.println(b.getBarrierInfo());
        System.out.println("-----------------------");

        int round = 1;
        while (true) {
            System.out.println("=== ROUND " + round + " ===");

            p.doDestroy(wz);
            p.doDestroy(jz);
            p.doDestroy(b);

            System.out.println(wz.getZombieInfo());
            System.out.println(jz.getZombieInfo());
            System.out.println(b.getBarrierInfo());
            System.out.println("-----------------------");

            if (b.isDestroyed()) {
                System.out.println("ZOMBIE MENANG! Barrier telah hancur total!");
                break;
            } else if (wz.isDead() && jz.isDead()) {
                System.out.println("PLANT MENANG! Semua zombie telah dikalahkan!");
                break;
            }

            round++;
        }

        System.out.println("=== GAME SELESAI ===");
    }
}
