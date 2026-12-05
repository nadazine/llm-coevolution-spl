package jab;

import jab.targeting.GuessFactorTargeting;
import jab.module.Bullet;
import jab.module.Module;
import jab.module.Radar;
import jab.module.Movement;
import jab.module.SelectEnemy;
import jab.module.Special;

public class ModuleBot extends Module {

    public ModuleBot() {
        super();
        gun = new GuessFactorTargeting(this);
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