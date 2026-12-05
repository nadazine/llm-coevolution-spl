package jab.gun;

public class DistancePowerGun extends Gun {
    public DistancePowerGun(Module bot) {
        super(bot);
    }

    public void fire() {
        double power = bot.radar.getEnemyDistance();
        bot.bulletInfo.setPower(power);
    }
}