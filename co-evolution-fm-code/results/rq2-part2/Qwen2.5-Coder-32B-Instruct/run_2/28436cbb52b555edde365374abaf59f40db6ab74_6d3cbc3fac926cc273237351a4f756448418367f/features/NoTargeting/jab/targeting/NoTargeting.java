package jab.targeting;

import jab.module.Module;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;

public class NoTargeting extends robocode.AdvancedRobot implements Module {

    @Override
    public void run() {
        // Initialize no targeting
    }

    public void onScannedRobot(ScannedRobotEvent e) {
        // Implement no targeting logic
    }

    @Override
    public void setBot(AdvancedRobot bot) {
        // Set the bot reference
    }
}