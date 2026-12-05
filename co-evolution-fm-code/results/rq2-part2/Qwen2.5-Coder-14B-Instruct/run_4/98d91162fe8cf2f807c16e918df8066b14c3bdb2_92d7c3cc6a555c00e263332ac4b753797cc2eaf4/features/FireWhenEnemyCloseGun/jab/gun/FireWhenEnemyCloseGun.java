package jab.gun;

public class FireWhenEnemyCloseGun extends Gun {

    public FireWhenEnemyCloseGun(Module bot) {
        super(bot);
    }

    public void fire() {
        if (bot.enemy.distance < someThreshold) {
            // Fire the gun
        }
    }

}