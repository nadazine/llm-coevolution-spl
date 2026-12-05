package jab.movement;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Movement;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;

public class RaikoMovement extends Movement {

    public RaikoMovement(Module bot) {
        super(bot);
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        AdvancedRobot robot = bot.robot;
        double angle = e.getBearing() + 90;
        robot.setTurnRight(angle);
        robot.setAhead(100);
    }

}