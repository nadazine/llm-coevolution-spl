package jab;

import jab.module.Module;
import jab.targeting.Targeting;
import jab.gun.Gun;

public class ModuleBot extends Module {
	private Targeting selectedTargeting;
	public ModuleBot() {
		selectedTargeting = new HeadOnTargeting(this);
	}

	public void setTargeting(String targetingName) {
		try {
			Class<Targeting> targetingClass = (Class<Targeting>) Class.forName("jab.targeting." + targetingName);
			this.selectedTargeting = targetingClass.getDeclaredConstructor(Module.class).newInstance(this);
		} catch (Exception e) {
			e.printStackTrace();
		}
		// Note: This simplified example assumes all targeting names are valid class names
	}

	public void doTargeting() {
		this.selectedTargeting.target();
	}

	private Gun gun;
	private long gunLastShot;

	ModuleBot() {
		this.gun = new MaximumPowerGun(this);
		// Construct other components as needed.
	}

	public void doFire() {
		if (System.currentTimeMillis() - this.gunLastShot >= this.gun.getCooldown()) {
			// Shoot a bullet using the gun
			this.gunLastShot = System.currentTimeMillis();
		}
	}
}