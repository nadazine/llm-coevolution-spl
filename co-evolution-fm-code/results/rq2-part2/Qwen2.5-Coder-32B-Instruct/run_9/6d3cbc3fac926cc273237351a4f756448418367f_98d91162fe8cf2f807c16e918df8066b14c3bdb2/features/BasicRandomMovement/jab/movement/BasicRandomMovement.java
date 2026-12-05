package jab.movement;
import jab.module.Module;
import robocode.AdvancedRobot;

import java.util.Random;

public class BasicRandomMovement extends Movement {
    public BasicRandomMovement(Module bot) {
        super(bot);
    }
    
    @Override
    public void move() {
        AdvancedRobot robot = bot.robot;
        Random random = new Random();
        robot.setTurnRight(random.nextInt(360));
        robot.ahead(100);
    }
}