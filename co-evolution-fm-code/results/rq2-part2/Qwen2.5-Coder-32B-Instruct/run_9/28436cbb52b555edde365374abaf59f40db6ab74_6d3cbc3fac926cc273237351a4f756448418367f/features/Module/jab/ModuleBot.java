package jab;

import jab.module.Module;
import jab.targeting.Targeting;

public class ModuleBot extends Module {

    Targeting selectedTargeting;

    public ModuleBot() {
        // Initialize with a default targeting, e.g., HeadOnTargeting
        selectedTargeting = new jab.targeting.HeadOnTargeting(this);
    }

    public void onScannedRobot(robocode.ScannedRobotEvent e) {
        selectedTargeting.onUpdate(e);
    }
}