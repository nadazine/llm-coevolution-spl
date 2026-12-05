package jab.targeting;

import jab.module.Targeting;
import jab.module.BotInfo;
import robocode.ScannedRobotEvent;

public class GuessFactorTargeting extends Targeting {

    public GuessFactorTargeting(BotInfo botInfo) {
        super(botInfo);
    }

    @Override
    public void onScannedRobot(robocode.ScannedRobotEvent e) {
        // Implementation to target using guess factor
    }
}