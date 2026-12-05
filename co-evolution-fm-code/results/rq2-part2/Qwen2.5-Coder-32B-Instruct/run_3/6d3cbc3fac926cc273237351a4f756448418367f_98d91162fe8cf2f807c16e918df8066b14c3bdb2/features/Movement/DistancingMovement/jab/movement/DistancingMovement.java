package jab.movement;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Movement;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;

public class DistancingMovement extends Movement {

    public DistancingMovement(Module bot) {
        super(bot);
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent event) {
        AdvancedRobot robot = bot.robot;
        double distance = event.getDistance();
        double angle = event.getBearing();
        if (distance < 200) {
            robot.setTurnRight(angle + 90);
        } else {
            robot.setTurnRight(angle);
        }
        robot.setAhead(distance);
    }
}