package jab.movement;

import robocode.AdvancedRobot;

public class LinearRammingMovement extends Movement {

    public LinearRammingMovement(AdvancedRobot bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement linear ramming movement logic
        bot.turnRight(bot.getHeading() - bot.getHeadingRadians() + bot.getGunHeadingRadians());
        bot.ahead(50);
    }
}