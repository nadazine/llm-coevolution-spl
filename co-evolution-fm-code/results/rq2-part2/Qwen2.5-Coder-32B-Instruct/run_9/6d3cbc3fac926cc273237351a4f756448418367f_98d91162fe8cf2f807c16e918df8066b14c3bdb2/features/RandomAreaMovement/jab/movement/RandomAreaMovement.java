package jab.movement;
import jab.module.Module;
import robocode.AdvancedRobot;

import java.util.Random;

public class RandomAreaMovement extends Movement {
    public RandomAreaMovement(Module bot) {
        super(bot);
    }
    
    @Override
    public void move() {
        AdvancedRobot robot = bot.robot;
        Random random = new Random();
        double x = random.nextDouble() * robot.getBattleFieldWidth();
        double y = random.nextDouble() * robot.getBattleFieldHeight();
        robot.setTurnGunRight(robot.getHeadingRadians() - Math.atan2(y - robot.getY(), x - robot.getX()));
        robot.setAhead(Math.sqrt(Math.pow(y - robot.getY(), 2) + Math.pow(x - robot.getX(), 2)));
    }
}