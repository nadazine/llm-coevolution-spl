package jab.movement;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Movement;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;

public class OscillatorMovement extends Movement {

    double oscillationDirection = 1;

    public OscillatorMovement(Module bot) {
        super(bot);
    }

    public void move() {
        AdvancedRobot robot = bot.robot;
        oscillationDirection *= -1;
        double x = robot.getX() + 100 * oscillationDirection;
        double y = robot.getY();
        robot.setTurnRightTowards(x, y);
        robot.setAhead(300);
    }
}