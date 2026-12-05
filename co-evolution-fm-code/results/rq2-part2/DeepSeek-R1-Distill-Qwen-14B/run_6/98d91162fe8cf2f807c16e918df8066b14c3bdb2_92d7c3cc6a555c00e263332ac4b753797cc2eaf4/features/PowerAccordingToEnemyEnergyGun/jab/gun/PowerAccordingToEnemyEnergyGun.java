package jab.gun;

public class PowerAccordingToEnemyEnergyGun extends Gun {
    public PowerAccordingToEnemyEnergyGun(Module bot) {
        super(bot);
    }

    public void fire() {
        double enemyEnergy = bot.radar.getEnemyEnergy();
        double power = 3 + (enemyEnergy / 100) * 2;
        bot.bulletInfo.setPower(power);
    }
}