package jab.movement;
import jab.module.Module;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import java.util.Iterator;
import java.util.HashMap;
import java.util.Map;

public class AntiGravityMovement extends Movement {
    private Map<String, Double> enemyDistances = new HashMap<>();
    
    public AntiGravityMovement(Module bot) {
        super(bot);
    }
    
    @Override
    public void move() {
        AdvancedRobot robot = bot.robot;
        if (bot.enemy != null) {
            enemyDistances.put(bot.enemy.name, bot.enemy.distance);
        }
        double sumX = 0, sumY = 0;
        Iterator<Map.Entry<String, Double>> iterator = enemyDistances.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry<String, Double> entry = iterator.next();
            BotInfo enemy = bot.botsInfo.get(entry.getKey());
            if (enemy == null) {
                iterator.remove();
                continue;
            }
            double contribution = 1000 / (entry.getValue() == 0 ? 0.01 : entry.getValue());
            sumX += (1 - contribution / 500) * (enemy.x - robot.getX());
            sumY += (1 - contribution / 500) * (enemy.y - robot.getY());
        }
        double angle = Math.toDegrees(Math.atan2(sumY, sumX) - robot.getHeadingRadians());
        robot.setTurnRight(angle);
        robot.setAhead(50);
    }
}