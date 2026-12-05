package jab;

public class ModuleBot extends Module {
	SelectEnemy selectEnemy = new LastScannedSelectEnemy(this);
	// No movement features instantiated here
}