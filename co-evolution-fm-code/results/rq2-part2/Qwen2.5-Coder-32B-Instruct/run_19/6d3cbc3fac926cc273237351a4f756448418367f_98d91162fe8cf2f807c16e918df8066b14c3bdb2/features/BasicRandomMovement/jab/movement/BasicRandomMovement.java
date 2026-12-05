package jab.movement;

import jab.Module;
import robocode.AdvancedRobot;
import robocode.HitRobotEvent;
import robocode.HitWallEvent;
import java.util.Random;

public class BasicRandomMovement extends Movement {
    private Random random = new Random();

    public BasicRandomMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        AdvancedRobot robot = bot.robot;
        robot.setAhead(random.nextInt(200) - 100);
        robot.setTurnRight(random.nextInt(360) - 180);
    }

    @Override
    public void onHitWall(HitWallEvent event) {
        AdvancedRobot robot = bot.robot;
        robot.back(50);
        robot.turnRight(180);
    }
}