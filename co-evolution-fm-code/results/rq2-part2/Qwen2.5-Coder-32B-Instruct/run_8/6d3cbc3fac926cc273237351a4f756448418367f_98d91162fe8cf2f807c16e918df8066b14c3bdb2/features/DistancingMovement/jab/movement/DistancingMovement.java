package jab.movement;

import jab.module.BotInfo;
import jab.module.Movement;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;

public class DistancingMovement extends Movement {

    public DistancingMovement(Movement bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement distancing movement logic
        double x = bot.getBattleFieldWidth() / 2;
        double y = bot.getBattleFieldHeight() / 2;
        Iterator<BotInfo> iterator = bot.botsInfo.values().iterator();
        while (iterator.hasNext()) {
            BotInfo e = iterator.next();
            if (!e.teammate && bot.distanceTo(e) < 100) {
                x = e.getX();
                y = e.getY();
            }
        }
        double angle = Math.toDegrees(Math.atan2(y - bot.getY(), x - bot.getX()));
        angle = angle - bot.getHeading();

        bot.setTurnRight(angle);
        bot.setBack(100);
        bot.execute();
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        bot.setTurnRight(bot.getHeading() - bot.getGunHeading());
        bot.execute();
    }
}