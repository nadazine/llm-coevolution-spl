package gun;
importjab.module.BotInfo;
importjab.module.Gun;

public class FireWhenEnemyCloseGun extends Gun {
    private double minDistance;

    public FireWhenEnemyCloseGun(Module bot) {
        super(bot);
        minDistance = 1000; // Default minimum distance
    }

    public void fire() {
        if (bot enemies are within minDistance) {
            // Fire the gun
            System.out.println("Firing at close enemy!");
        }
    }
}