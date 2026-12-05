package jab;

import jab.targeting.GuessFactorTargeting;
import jab.module.Module;

public class ModuleBot extends Module {

    GuessFactorTargeting guessFactorTargeting = new GuessFactorTargeting(this);

    @Override
    public void onScannedRobot(robocode.ScannedRobotEvent e) {
        guessFactorTargeting.onScannedRobot(e);
        super.onScannedRobot(e);
    }

    // Additional methods can be added here
}