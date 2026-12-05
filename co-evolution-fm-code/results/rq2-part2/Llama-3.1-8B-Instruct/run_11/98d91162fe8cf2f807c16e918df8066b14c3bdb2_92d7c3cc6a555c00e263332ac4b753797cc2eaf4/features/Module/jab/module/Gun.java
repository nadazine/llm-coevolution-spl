package jab.module;
import jab.module.BotInfo;
import jab.module.Module;

public class Gun {

    private MinimumPowerGun power;
    private FireWhenEnemyCloseGun closeGun;
    private DistancePowerGun distancePower;
    private PowerAccordingToEnergyGun powerAccordingToEnergy;
    private PowerAccordingToEnemyEnergyGun powerAccordingToEnemyEnergy;

    public Gun(Module bot) {
        this.power = new MinimumPowerGun(bot);
        this.closeGun = new FireWhenEnemyCloseGun(bot);
        this.distancePower = new DistancePowerGun(bot);
        this.powerAccordingToEnergy = new PowerAccordingToEnergyGun(bot);
        this.powerAccordingToEnemyEnergy = new PowerAccordingToEnemyEnergyGun(bot);
    }

}