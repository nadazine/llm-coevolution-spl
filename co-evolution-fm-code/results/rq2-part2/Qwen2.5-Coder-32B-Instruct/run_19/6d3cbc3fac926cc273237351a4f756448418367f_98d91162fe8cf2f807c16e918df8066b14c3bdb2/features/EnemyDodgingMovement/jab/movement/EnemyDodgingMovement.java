package jab.movement;

import jab.Module;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;

public class EnemyDodgingMovement extends Movement {
    public EnemyDodgingMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        AdvancedRobot robot = bot.robot;
        robot.setAhead(100);
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        AdvancedRobot robot = bot.robot;
        robot.setTurnRight(e.getBearing() + 90);
        robot.setAhead(100);
    }
}