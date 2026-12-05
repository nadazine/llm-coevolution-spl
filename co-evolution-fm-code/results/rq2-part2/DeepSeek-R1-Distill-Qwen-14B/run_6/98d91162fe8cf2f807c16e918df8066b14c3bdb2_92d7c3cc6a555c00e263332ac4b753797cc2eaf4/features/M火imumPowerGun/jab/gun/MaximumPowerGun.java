package jab.gun;

public class MaximumPowerGun extends Gun {
    public MaximumPowerGun(Module bot) {
        super(bot);
    }

    public void fire() {
        bot.bulletInfo.setPower(100);
    }
}