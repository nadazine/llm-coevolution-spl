package jab.movement;

import jab.module.BotInfo;
import jab.module.Movement;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import java.util.Iterator;

public class AntiGravityMovement extends Movement {

    public AntiGravityMovement(Movement bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement anti-gravity movement logic
        double x = 0;
        double y = 0;
        double friendliness = 1;
        Iterator<BotInfo> iterator = bot.botsInfo.values().iterator();
        while (iterator.hasNext()) {
            BotInfo e = iterator.next();
            double multiplier = 1 / Math.pow(bot.distanceTo(e), 2);
            x += e.getX() * multiplier * (e.teammate ? friendliness : -friendliness);
            y += e.getY() * multiplier * (e.teammate ? friendliness : -friendliness);
        }
        x /= bot.botsInfo.size();
        y /= bot.botsInfo.size();

        double angle = Math.toDegrees(Math.atan2(y - bot.getY(), x - bot.getX()));
        angle = angle - bot.getHeading();

        bot.setTurnRight(angle);
        bot.setAhead(-100);
        bot.execute();
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        bot.setTurnRight(bot.getHeading() - bot.getGunHeading());
        bot.execute();
    }
}