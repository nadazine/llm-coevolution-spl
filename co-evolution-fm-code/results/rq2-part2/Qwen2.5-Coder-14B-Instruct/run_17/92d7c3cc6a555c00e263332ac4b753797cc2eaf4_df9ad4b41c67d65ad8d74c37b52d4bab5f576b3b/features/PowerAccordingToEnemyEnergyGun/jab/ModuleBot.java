package jab;

public class ModuleBot extends Module {
	Gun gun = new PowerAccordingToEnemyEnergyGun(this);
	// No movement features instantiated here
}