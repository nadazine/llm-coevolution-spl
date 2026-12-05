package jab.movement;

import jab.Module;
import robocode.AdvancedRobot;

public class OscillatorMovement extends Movement {
    private boolean movingForward = true;

    public OscillatorMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        AdvancedRobot robot = bot.robot;
        if (movingForward) {
            robot.setAhead(100);
        } else {
            robot.setBack(100);
        }
        movingForward = !movingForward;
    }
}