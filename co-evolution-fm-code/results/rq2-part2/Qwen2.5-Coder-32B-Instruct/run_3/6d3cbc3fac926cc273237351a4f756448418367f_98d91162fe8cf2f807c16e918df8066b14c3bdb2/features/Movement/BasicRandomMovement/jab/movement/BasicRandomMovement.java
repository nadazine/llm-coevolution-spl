package jab.movement;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Movement;
import robocode.AdvancedRobot;

import java.util.Random;

public class BasicRandomMovement extends Movement {

    private Random random = new Random();

    public BasicRandomMovement(Module bot) {
        super(bot);
    }

    public void move() {
        AdvancedRobot robot = bot.robot;
        robot.setAhead(random.nextInt(200) - 100);
        robot.setTurnRight(random.nextInt(360));
    }
}