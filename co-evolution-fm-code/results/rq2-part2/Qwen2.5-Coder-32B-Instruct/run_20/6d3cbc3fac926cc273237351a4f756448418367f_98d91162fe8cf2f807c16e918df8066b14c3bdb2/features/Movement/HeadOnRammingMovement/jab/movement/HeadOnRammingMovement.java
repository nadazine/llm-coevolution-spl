package jab.movement;

import robocode.AdvancedRobot;

public class HeadOnRammingMovement extends Movement {

    public HeadOnRammingMovement(AdvancedRobot bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement head-on ramming movement logic
        bot.turnRight(bot.getHeading() - bot.getHeadingRadians() + bot.getGunHeadingRadians());
        bot.ahead(100);
    }
}