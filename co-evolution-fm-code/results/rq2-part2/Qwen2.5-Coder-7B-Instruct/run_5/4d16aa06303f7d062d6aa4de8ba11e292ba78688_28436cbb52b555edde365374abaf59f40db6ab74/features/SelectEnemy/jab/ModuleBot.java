package jab;

import jab.selectEnemy.ClusterSelectEnemy;
import jab.selectEnemy.ClosestSelectEnemy;
import jab.selectEnemy.LeaderSelectEnemy;
import jab.selectEnemy.LastScannedSelectEnemy;
import jab.selectEnemy.StrongestSelectEnemy;
import jab.selectEnemy.WeakestSelectEnemy;
import jab.module.BulletInfo;
import jab.module.BotInfo;
import jab.module.Module;
import jab.module.SelectEnemy;
import jab.module.Special;
import jab.module.Targeting;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy;

	public ModuleBot(String selectEnemyStrategy) {
		switch (selectEnemyStrategy) {
			case "Closest":
				selectedSelectEnemy = new ClosestSelectEnemy(this);
				break;
			case "Leader":
				selectedSelectEnemy = new LeaderSelectEnemy(this);
				break;
			case "LastScanned":
				selectedSelectEnemy = new LastScannedSelectEnemy(this);
				break;
			case "Strongest":
				selectedSelectEnemy = new StrongestSelectEnemy(this);
				break;
			case "Weakest":
				selectedSelectEnemy = new WeakestSelectEnemy(this);
				break;
		}
	}
}