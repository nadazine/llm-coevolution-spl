package jab.movement;

import robocode.AdvancedRobot;

public class AntiGravityMovement extends Movement {

    public AntiGravityMovement(AdvancedRobot bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement anti-gravity movement logic
        bot.setAhead(100);
        bot.setTurnRight(45);
        bot.execute();
    }
}