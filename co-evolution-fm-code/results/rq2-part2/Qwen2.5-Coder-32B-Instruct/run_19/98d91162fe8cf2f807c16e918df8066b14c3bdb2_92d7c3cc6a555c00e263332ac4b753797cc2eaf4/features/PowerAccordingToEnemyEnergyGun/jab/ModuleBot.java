package jab;

import jab.gun.PowerAccordingToEnemyEnergyGun;
import jab.module.Bullet;
import jab.module.Module;
import jab.module.Radar;
import jab.module.Movement;
import jab.module.SelectEnemy;
import jab.module.Special;
import jab.module.Targeting;

public class ModuleBot extends Module {

    public ModuleBot() {
        super();
        gun = new PowerAccordingToEnemyEnergyGun(this);
    }

    @Override
    public void run() {
        // Run logic implementation
    }

    @Override
    public void onScannedRobot(robocode.ScannedRobotEvent event) {
        gun.onScannedRobot(event);
    }

    @Override
    public void onEvent(robocode.Event event) {
        super.onEvent(event);
    }
}