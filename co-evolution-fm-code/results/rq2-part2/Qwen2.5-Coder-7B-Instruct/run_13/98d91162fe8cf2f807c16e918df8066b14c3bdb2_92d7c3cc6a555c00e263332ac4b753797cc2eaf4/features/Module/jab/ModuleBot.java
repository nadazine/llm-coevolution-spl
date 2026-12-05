package jab;

import jab.module.Module;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy = new ClosestSelectEnemy(this);
    GuessFactorTargeting guessFactorTargeting = new GuessFactorTargeting(this);
    Gun[] guns = {
        new MaximumPowerGun(this),
        new FireWhenEnemyCloseGun(this),
        new DistancePowerGun(this),
        new PowerAccordingToEnergyGun(this),
        new PowerAccordingToEnemyEnergyGun(this),
        new CeaseFireGun(this),
        new ChaseBullet(this),
        new MinimumPowerGun(this),
        new MouseClickGun(this)
    };
}