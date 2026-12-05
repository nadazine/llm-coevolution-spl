package jab.gun;

public class PowerAccordingToEnergyGun extends Gun {
    public PowerAccordingToEnergyGun(Module bot) {
        super(bot);
    }

    public void fire() {
        double energyRatio = bot.radar.getEnergy() / bot.radar.getMaxEnergy();
        double power = 3 + energyRatio * 2;
        bot.bulletInfo.setPower(power);
    }
}