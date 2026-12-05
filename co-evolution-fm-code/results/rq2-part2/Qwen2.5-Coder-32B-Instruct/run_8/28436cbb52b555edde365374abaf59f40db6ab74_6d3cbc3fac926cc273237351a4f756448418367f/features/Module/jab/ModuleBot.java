package jab;

import jab.module.Module;
import jab.module.Targeting;
import robocode.ScannedRobotEvent;

public class ModuleBot extends Module {

    Targeting targeting;

    public ModuleBot() {
        // Initialize other parts...
        // Depending on feature selection, initialize the targeting
        // Example: targeting = new HeadOnTargeting(this);
        // This should be configurable based on the feature model selection
    }

    public void onScannedRobot(ScannedRobotEvent e) {
        if (targeting != null) {
            targeting.onScannedRobot(e);
        }
    }
}