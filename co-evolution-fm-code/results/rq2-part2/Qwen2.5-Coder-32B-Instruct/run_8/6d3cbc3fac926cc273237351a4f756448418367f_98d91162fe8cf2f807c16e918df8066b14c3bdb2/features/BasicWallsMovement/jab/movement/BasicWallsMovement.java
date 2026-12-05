package jab.movement;

import jab.module.BotInfo;
import jab.module.Movement;
import robocode.AdvancedRobot;
import robocode.HitWallEvent;

public class BasicWallsMovement extends Movement {

    public BasicWallsMovement(Movement bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement basic walls movement logic
        bot.goForward(100);
        bot.setTurnLeft(90);
        bot.execute();
    }

    @Override
    public void onHitWall(HitWallEvent e) {
        bot.setTurnLeft(180);
        bot.execute();
    }
}