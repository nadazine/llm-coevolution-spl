package jab.gun;

public class MinimumPowerGun extends Gun {
    public MinimumPowerGun(Module bot) {
        super(bot);
    }

    public void fire() {
        bot.bulletInfo.setPower(0.1);
    }
}