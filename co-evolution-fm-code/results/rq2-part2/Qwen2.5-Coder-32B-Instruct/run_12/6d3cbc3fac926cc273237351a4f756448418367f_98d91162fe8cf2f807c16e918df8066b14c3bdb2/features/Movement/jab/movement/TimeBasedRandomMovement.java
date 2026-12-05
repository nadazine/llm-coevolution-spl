package jab.movement;
import jab.module.Module;
import robocode.AdvancedRobot;

public class TimeBasedRandomMovement extends BaseMovement {
    public TimeBasedRandomMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Random movement based on time
        AdvancedRobot robot = bot.robot;
        int direction = (int) (Math.random() * 4);
        switch (direction) {
            case 0: robot.setAhead(100); break;
            case 1: robot.setBack(100); break;
            case 2: robot.setTurnLeft(90); break;
            case 3: robot.setTurnRight(90); break;
        }
    }
}