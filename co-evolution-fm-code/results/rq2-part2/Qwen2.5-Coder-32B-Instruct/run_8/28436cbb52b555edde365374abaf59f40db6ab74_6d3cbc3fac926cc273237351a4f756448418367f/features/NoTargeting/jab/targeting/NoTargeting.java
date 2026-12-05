package jab.targeting;

import jab.module.Module;
import robocode.ScannedRobotEvent;

public class NoTargeting extends Module {

    public NoTargeting(Module bot) {
        super(bot);
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        // Do nothing
    }
}