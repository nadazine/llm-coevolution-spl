package jab.movement;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Movement;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;

public class BasicPerpendicularMovement extends Movement {

    public BasicPerpendicularMovement(Module bot) {
        super(bot);
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent event) {
        AdvancedRobot robot = bot.robot;
        double angle = event.getBearing() - 90;
        robot.setTurnLeft(angle);
        robot.setAhead(100);
    }
}