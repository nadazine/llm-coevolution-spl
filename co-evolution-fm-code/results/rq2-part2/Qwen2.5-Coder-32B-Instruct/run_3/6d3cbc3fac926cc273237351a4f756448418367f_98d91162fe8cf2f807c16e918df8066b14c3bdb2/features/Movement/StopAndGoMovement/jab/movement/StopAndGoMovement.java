package jab.movement;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Movement;
import robocode.AdvancedRobot;
import java.util.Random;

public class StopAndGoMovement extends Movement {

    private final int GO_DISTANCE = 50;
    private final int DELAY = 50;
    private int delayCount = 0;
    private int moveDirection = 1;
    private Random random = new Random();

    public StopAndGoMovement(Module bot) {
        super(bot);
    }

    public void move() {
        AdvancedRobot robot = bot.robot;
        if (delayCount < DELAY) {
            robot.setAhead(0);
            delayCount++;
        } else {
            robot.setAhead(GO_DISTANCE * moveDirection);
            moveDirection *= -1;
            delayCount = 0;
        }
    }
}