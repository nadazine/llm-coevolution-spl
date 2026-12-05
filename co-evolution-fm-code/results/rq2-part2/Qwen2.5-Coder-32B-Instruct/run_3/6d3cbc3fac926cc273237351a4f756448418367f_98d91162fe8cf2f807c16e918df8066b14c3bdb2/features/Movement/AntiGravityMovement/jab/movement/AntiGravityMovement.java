package jab.movement;

import jab.module.BotInfo;
import jab.module.Module;
import jab.module.Movement;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import java.util.Iterator;
import java.util.HashMap;

public class AntiGravityMovement extends Movement {

    private static final double AGGREGATION_FACTOR = 20;
    private static final double REJECTION_FACTOR = 100;
    private HashMap<String, BotInfo> botMap;

    public AntiGravityMovement(Module bot) {
        super(bot);
        botMap = (HashMap<String, BotInfo>) bot.botsInfo;
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        double x = 0;
        double y = 0;
        double ratio = REJECTION_FACTOR;
        Vector myPosition = new Vector(bot.robot.getX(), bot.robot.getY());
        for (Iterator<BotInfo> iterator = botMap.values().iterator(); iterator.hasNext(); ) {
            BotInfo botInfo = iterator.next();
            if (botInfo != null) {
                Vector otherPosition = new Vector(botInfo.getX(), botInfo.getY());
                Vector vector = myPosition.sub(otherPosition);
                if (botInfo.getName().equals(e.getName())) {
                    ratio = REJECTION_FACTOR;
                } else {
                    ratio = AGGREGATION_FACTOR;
                }
                vector = vector.scale(1.0 / vector.size() / vector.size() * ratio);
                x += vector.x;
                y += vector.y;
            }
        }
        double diff = Math.toDegrees(Math.atan2(y, x));
        bot.robot.setTurnRight(diff);
        bot.robot.setAhead(x);
    }

    private class Vector {
        double x;
        double y;

        Vector(double x, double y) {
            this.x = x;
            this.y = y;
        }

        Vector sub(Vector another) {
            return new Vector(this.x - another.x, this.y - another.y);
        }

        double size() {
            return Math.sqrt(this.x * this.x + this.y * this.y);
        }

        Vector scale(double scalar) {
            return new Vector(this.x * scalar, this.y * scalar);
        }
    }
}