package jab.gun;

public class FireWhenEnemyCloseGun extends Gun {
    public FireWhenEnemyCloseGun(Module bot) {
        super(bot);
    }

    public void fire() {
        double distance = bot.radar.getClosestEnemyDistance();
        if (distance < 100) {
            super.fire();
        }
    }
}