package jab.gun;

public class PowerAccordingToEnemyEnergyGun extends Gun {
    public PowerAccordingToEnemyEnergyGun(Module bot) {
        super(bot);
    }

    public void fire() {
        double enemyEnergy = bot.radar.getEnemyEnergy();
        setPower(enemyEnergy);
        super.fire();
    }
}