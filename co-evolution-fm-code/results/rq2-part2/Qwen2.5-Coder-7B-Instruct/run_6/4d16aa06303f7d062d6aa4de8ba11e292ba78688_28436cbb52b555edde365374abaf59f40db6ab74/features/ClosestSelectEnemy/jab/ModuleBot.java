package jab;

import jab.selectEnemy.ClosestSelectEnemy;

public class ModuleBot extends Module {
	SelectEnemy selectedSelectEnemy;
	
	public ModuleBot() {
		// Check feature model to instantiate the correct SelectEnemy
		if (getBotInfo().isFeatureEnabled("ClosestSelectEnemy")) {
			selectedSelectEnemy = new ClosestSelectEnemy(this);
		} else if (getBotInfo().isFeatureEnabled("LeaderSelectEnemy")) {
			selectedSelectEnemy = new LeaderSelectEnemy(this);
		} else {
			selectedSelectEnemy = new SelectEnemy(this);
		}
	}
	
	public void update() {
		selectedSelectEnemy.select();
		// Other update logic
	}
}