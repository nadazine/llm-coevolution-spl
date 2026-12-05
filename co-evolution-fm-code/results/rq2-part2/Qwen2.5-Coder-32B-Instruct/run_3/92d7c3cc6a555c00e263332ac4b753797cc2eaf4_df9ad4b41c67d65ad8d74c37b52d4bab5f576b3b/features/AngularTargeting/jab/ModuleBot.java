package jab;

import jab.targeting.AngularTargeting;
import jab.module.Module;

public class ModuleBot extends Module {

    AngularTargeting angularTargeting = new AngularTargeting(this);

    @Override
    public void onScannedRobot(robocode.ScannedRobotEvent e) {
        angularTargeting.onScannedRobot(e);
        super.onScannedRobot(e);
    }

    // Additional methods can be added here
}