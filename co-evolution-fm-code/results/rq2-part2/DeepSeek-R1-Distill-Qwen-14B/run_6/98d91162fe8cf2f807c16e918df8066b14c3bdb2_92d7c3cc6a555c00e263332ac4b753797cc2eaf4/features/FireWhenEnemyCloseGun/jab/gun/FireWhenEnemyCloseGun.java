package jab.gun;

public class FireWhenEnemyCloseGun extends Gun {
    public FireWhenEnemyCloseGun(Module bot) {
        super(bot);
    }

    public void fire() {
        if (bot.radar.getEnemyDistance() < 5) {
            bot.bulletInfo.setPower(100);
            bot.bulletInfo.setBulletCount(5);
        } else {
            bot.bulletInfo.setPower(30);
            bot.bulletInfo.setBulletCount(1);
        }
    }
}