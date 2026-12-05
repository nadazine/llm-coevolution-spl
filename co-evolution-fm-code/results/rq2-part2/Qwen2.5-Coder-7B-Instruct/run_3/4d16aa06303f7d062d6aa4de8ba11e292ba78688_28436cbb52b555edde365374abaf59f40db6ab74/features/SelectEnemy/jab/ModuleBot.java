package jab;

import jab.module.BulletInfo;
import jab.module.BulletInfoEnemy;
import jab.module.Gun;
import jab.module.Module;
import jab.module.Movement;
import jab.module.Part;
import jab.module.Radar;
import jab.module.SelectEnemy;
import jab.radar.*;

public class ModuleBot extends Module {
    SelectEnemy selectedSelectEnemy;

    public ModuleBot() {
        // Initialize the SelectEnemy strategy based on the feature model
        if (this.hasFeature("LastScannedSelectEnemy")) {
            selectedSelectEnemy = new LastScannedSelectEnemy();
        } else if (this.hasFeature("LeaderSelectEnemy")) {
            selectedSelectEnemy = new LeaderSelectEnemy();
        } else if (this.hasFeature("WeakestSelectEnemy")) {
            selectedSelectEnemy = new WeakestSelectEnemy();
        } else if (this.hasFeature("StrongestSelectEnemy")) {
            selectedSelectEnemy = new StrongestSelectEnemy();
        }
    }

    public void execute() {
        selectEnemy();
        moveMouse();
        turnMovement();
        jumpedGun();
    }

    public void selectEnemy() {
        Module enemy = selectedSelectEnemy.select(this);
        this.enemyTarget = enemy;
    }

    // ... other methods remain the same
}