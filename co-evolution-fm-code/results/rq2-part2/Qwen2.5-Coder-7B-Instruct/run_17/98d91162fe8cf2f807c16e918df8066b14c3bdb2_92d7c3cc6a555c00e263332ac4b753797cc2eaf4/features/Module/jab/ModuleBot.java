package jab;

public class ModuleBot {
    SelectEnemy selectedSelectEnemy;
    GuessFactorTargeting guessFactorTargeting;
    FireWhenEnemyCloseGun fireWhenEnemyCloseGun;
    DistancePowerGun distancePowerGun;
    PowerAccordingToEnergyGun powerAccordingToEnergyGun;
    PowerAccordingToEnemyEnergyGun powerAccordingToEnemyEnergyGun;
    ChaseBullet chaseBullet;
    MinimumPowerGun minimumPowerGun;

    public ModuleBot() {
        selectedSelectEnemy = new ClosestSelectEnemy(this);
        guessFactorTargeting = new GuessFactorTargeting(this);
        fireWhenEnemyCloseGun = new FireWhenEnemyCloseGun(this);
        distancePowerGun = new DistancePowerGun(this);
        powerAccordingToEnergyGun = new PowerAccordingToEnergyGun(this);
        powerAccordingToEnemyEnergyGun = new PowerAccordingToEnemyEnergyGun(this);
        chaseBullet = new ChaseBullet(this);
        minimumPowerGun = new MinimumPowerGun(this);
    }
}