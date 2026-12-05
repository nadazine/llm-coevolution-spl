package jab.movement;

import robocode.AdvancedRobot;

public class EnemyDodgingMovement extends Movement {

    public EnemyDodgingMovement(AdvancedRobot bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement enemy dodging movement logic
        bot.setAhead(100);
        bot.setTurnRight(90);
        bot.execute();
    }
}