package jab.movement;

import jab.module.BotInfo;
import jab.module.Movement;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import java.util.Iterator;

public class EnemyDodgingMovement extends Movement {

    public EnemyDodgingMovement(Movement bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement enemy dodging movement logic
        double angle = 0;
        Iterator<BotInfo> iterator = bot.botsInfo.values().iterator();
        while (iterator.hasNext()) {
            BotInfo e = iterator.next();
            if (!e.teammate) {
                double bulletSpeed = 20;
                double distance = bot.distanceTo(e);
                double time = distance / bulletSpeed;
                double futureX = e.getX() + e.getVelocity() * Math.sin(Math.toRadians(e.getHeading())) * time;
                double futureY = e.getY() + e.getVelocity() * Math.cos(Math.toRadians(e.getHeading())) * time;
                double futureAngle = Math.toDegrees(Math.atan2(futureY - bot.getY(), futureX - bot.getX()));
                angle += futureAngle - bot.getHeading();
            }
        }
        angle /= bot.botsInfo.size();
        bot.setTurnRight(angle);
        bot.setAhead(100);
        bot.execute();
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        bot.setTurnRight(bot.getHeading() - bot.getGunHeading());
        bot.execute();
    }
}