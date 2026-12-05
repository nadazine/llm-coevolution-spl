// Updated ModuleBot.java
package jab;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy =  new ClosestSelectEnemy(this);
    GuessFactorTargeting guessFactorTargeting = new GuessFactorTargeting(this);
    FireWhenEnemyCloseGun fireWhenEnemyCloseGun = new FireWhenEnemyCloseGun(this);
    DistancePowerGun distancePowerGun = new DistancePowerGun(this);
    PowerAccordingToEnergyGun powerAccordingToEnergyGun = new PowerAccordingToEnergyGun(this);
    PowerAccordingToEnemyEnergyGun powerAccordingToEnemyEnergyGun = new PowerAccordingToEnemyEnergyGun(this);
    ChaseBullet chaseBullet = new ChaseBullet(this);
    MinimumPowerGun minimumPowerGun = new MinimumPowerGun(this);

    public void update() {
        selectedSelectEnemy.select();
        guessFactorTargeting.target();
        fireWhenEnemyCloseGun.fire();
        distancePowerGun.setPower();
        powerAccordingToEnergyGun.setPower();
        powerAccordingToEnemyEnergyGun.setPower();
        chaseBullet.fire();
        minimumPowerGun.setPower();
    }
}