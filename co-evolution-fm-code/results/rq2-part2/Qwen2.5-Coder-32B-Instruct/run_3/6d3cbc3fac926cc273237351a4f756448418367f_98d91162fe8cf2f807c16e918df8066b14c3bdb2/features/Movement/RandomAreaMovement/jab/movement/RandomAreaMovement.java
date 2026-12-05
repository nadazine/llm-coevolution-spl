package jab.movement;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Movement;
import robocode.AdvancedRobot;

import java.util.Random;

public class RandomAreaMovement extends Movement {

    private Random random = new Random();
    private double aimX;
    private double aimY;

    public RandomAreaMovement(Module bot) {
        super(bot);
        recalculateAim();
    }

    public void move() {
        AdvancedRobot robot = bot.robot;
        if (Math.abs(robot.getX() - aimX) < 100 && Math.abs(robot.getY() - aimY) < 100) {
            recalculateAim();
        }
        robot.setTurnGunRight(robot.getHeadingRadians() - robot.getGunHeadingRadians());
        robot.setAhead(Math.random() * 200);
        robot.setTurnRightTowards(aimX, aimY);
    }

    private void recalculateAim() {
        AdvancedRobot robot = bot.robot;
        aimX = robot.getX() + random.nextDouble() * 800 - 400;
        aimY = robot.getY() + random.nextDouble() * 600 - 300;
    }
}