package jab.movement;

import jab.module.BotInfo;
import jab.module.Movement;
import robocode.AdvancedRobot;
import robocode.HitWallEvent;

public class WallsMovementWithWallSmoothing extends Movement {

    public WallsMovementWithWallSmoothing(Movement bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement walls movement with wall smoothing logic
        bot.setAhead(100);
        bot.setTurnRight(bot.getHeading() - bot.getGunHeading());
        bot.execute();
    }

    @Override
    public void onHitWall(HitWallEvent e) {
        bot.setTurnRight(180);
        bot.execute();
    }
}