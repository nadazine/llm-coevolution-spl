package jab;

import jab.module.Module;
import jab.targeting.GuessFactorTargeting;
import jab.gun.FireWhenEnemyCloseGun;
import jab.gun.DistancePowerGun;
import jab.gun.PowerAccordingToEnergyGun;
import jab.gun.PowerAccordingToEnemyEnergyGun;
import jab.gun.ChaseBullet;
import jab.gun.MinimumPowerGun;

public class ModuleBot extends Module {
	GuessFactorTargeting guessFactorTargeting = new GuessFactorTargeting();
	FireWhenEnemyCloseGun fireWhenEnemyCloseGun = new FireWhenEnemyCloseGun();
	DistancePowerGun distancePowerGun = new DistancePowerGun();
	PowerAccordingToEnergyGun powerAccordingToEnergyGun = new PowerAccordingToEnergyGun();
	PowerAccordingToEnemyEnergyGun powerAccordingToEnemyEnergyGun = new PowerAccordingToEnemyEnergyGun();
	ChaseBullet chaseBullet = new ChaseBullet();
	MinimumPowerGun minimumPowerGun = new MinimumPowerGun();
}