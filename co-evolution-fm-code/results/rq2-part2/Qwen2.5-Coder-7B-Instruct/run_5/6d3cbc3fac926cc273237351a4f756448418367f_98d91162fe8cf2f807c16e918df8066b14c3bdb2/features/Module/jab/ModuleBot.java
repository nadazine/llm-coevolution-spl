package jab;

import jab.module.Module;
import jab.module.Radar;
import jab.module.SelectEnemy;
import jab.module.Targeting;
import jab.movement.Movement;

public class ModuleBot extends Module {
	private SelectEnemy selectedSelectEnemy;
	private Movement movement;
	private Targeting targeting;

	public ModuleBot() {
		this.selectedSelectEnemy = new LastScannedSelectEnemy(this);
		this.movement = new KeyboardMovement();
		this.targeting = new AngularTargeting(this, this.radar);
	}

	public void update() {
		selectedSelectEnemy.select();
		movement.move();
		targeting.target();
	}
}