package jab.movement;

import jab.module.Module;
import robocode.AdvancedRobot;

public class OscillatorMovement extends Movement {

    public OscillatorMovement(Module bot) {
        super(bot);
    }

    @Override
    public void move() {
        AdvancedRobot robot = bot.robot;
        // Implement oscillator movement logic here
        robot.setAhead(150);
        robot.turnRight(120);
    }
}