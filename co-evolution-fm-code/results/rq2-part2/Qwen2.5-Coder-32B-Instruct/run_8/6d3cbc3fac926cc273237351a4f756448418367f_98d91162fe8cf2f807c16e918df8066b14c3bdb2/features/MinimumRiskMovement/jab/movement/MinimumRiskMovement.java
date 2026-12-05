package jab.movement;

import jab.module.BotInfo;
import jab.module.Movement;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import java.util.Iterator;

public class MinimumRiskMovement extends Movement {

    public MinimumRiskMovement(Movement bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement minimum risk movement logic
        double x = bot.getBattleFieldWidth() / 2;
        double y = bot.getBattleFieldHeight() / 2;
        double minRisk = Double.MAX_VALUE;
        Iterator<BotInfo> iterator = bot.botsInfo.values().iterator();
        while (iterator.hasNext()) {
            BotInfo e = iterator.next();
            if (!e.teammate) {
                double risk = Math.pow(bot.distanceTo(e), 2);
                if (risk < minRisk) {
                    minRisk = risk;
                    x = e.getX();
                    y = e.getY();
                }
            }
        }
        double angle = Math.toDegrees(Math.atan2(y - bot.getY(), x - bot.getX()));
        angle = angle - bot.getHeading();

        bot.setTurnRight(angle);
        bot.setAhead(-50);
        bot.execute();
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        bot.setTurnRight(bot.getHeading() - bot.getGunHeading());
        bot.execute();
    }
}