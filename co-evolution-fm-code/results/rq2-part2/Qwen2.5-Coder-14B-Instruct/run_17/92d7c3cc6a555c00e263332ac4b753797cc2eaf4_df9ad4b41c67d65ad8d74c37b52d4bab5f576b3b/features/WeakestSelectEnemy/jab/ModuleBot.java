package jab;

public class ModuleBot extends Module {
	SelectEnemy selectEnemy = new WeakestSelectEnemy(this);
	// No movement features instantiated here
}