package jab.movement;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Movement;
import robocode.AdvancedRobot;
import java.util.Random;

public class ButterflyMovement extends Movement {

    private double startX;
    private double startY;
    private double wayX;
    private double wayY;
    private int direction;
    private Random random = new Random();

    public ButterflyMovement(Module bot) {
        super(bot);
        startX = bot.robot.getX();
        startY = bot.robot.getY();
        wayX = startX + random.nextDouble()*500 - 250;
        wayY = startY + random.nextDouble()*500 - 250;
        direction = -1;
    }

    public void move() {
        AdvancedRobot robot = bot.robot;
        double heading = robot.getHeadingRadians();
        double deltaX = Math.abs(robot.getX() - wayX);
        double deltaY = Math.abs(robot.getY() - wayY);

        if (deltaX < 20 && deltaY < 20) {
            wayX = startX + random.nextDouble()*500 - 250;
            wayY = startY + random.nextDouble()*500 - 250;
            direction *= -1;
        }

        robot.setTurnRightRadians(Math.atan2(wayY - robot.getY(), wayX - robot.getX()) - heading);
        robot.setAhead(direction * 150);
    }
}