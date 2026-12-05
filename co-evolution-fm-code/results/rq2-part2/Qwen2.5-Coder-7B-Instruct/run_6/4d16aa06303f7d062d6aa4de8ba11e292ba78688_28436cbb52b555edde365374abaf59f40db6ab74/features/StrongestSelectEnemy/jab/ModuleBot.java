package jab;

import jab.selectEnemy.StrongestSelectEnemy;

public class ModuleBot extends Module {
	SelectEnemy selectedSelectEnemy;
	
	public ModuleBot() {
		// Check feature model to instantiate the correct SelectEnemy
		if (getBotInfo().isFeatureEnabled("StrongestSelectEnemy")) {
			selectedSelectEnemy = new StrongestSelectEnemy(this);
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