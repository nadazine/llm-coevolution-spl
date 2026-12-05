package jab.gun;

public class DistancePowerGun extends Gun {
    public DistancePowerGun(Module bot) {
        super(bot);
    }

    public void fire() {
        double distance = bot.radar.getClosestEnemyDistance();
        setPower(bot.energy * distance);
        super.fire();
    }
}