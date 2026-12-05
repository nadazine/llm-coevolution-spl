package jab.movement;
import jab.module.Module;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import java.util.Map;
import java.util.HashMap;
import java.util.Iterator;

public class RaikoMovement extends Movement {
    private Map<String, Integer> enemyCounts = new HashMap<>();
    
    public RaikoMovement(Module bot) {
        super(bot);
    }
    
    @Override
    public void move() {
        AdvancedRobot robot = bot.robot;
        if (bot.enemy != null) {
            enemyCounts.put(bot.enemy.name, enemyCounts.getOrDefault(bot.enemy.name, 0) + 1);
        }
        String riskiestEnemy = null;
        int maxCount = 0;
        Iterator<Map.Entry<String, Integer>> iterator = enemyCounts.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry<String, Integer> entry = iterator.next();
            BotInfo enemy = bot.botsInfo.get(entry.getKey());
            if (enemy == null) {
                iterator.remove();
            } else {
                if (entry.getValue() > maxCount) {
                    riskiestEnemy = entry.getKey();
                    maxCount = entry.getValue();
                }
            }
        }
        if (riskiestEnemy != null) {
            BotInfo enemy = bot.botsInfo.get(riskiestEnemy);
            double deltaX = robot.getX() - enemy.x;
            double deltaY = robot.getY() - enemy.y;
            double angle = Math.toDegrees(Math.atan2(deltaY, deltaX) - robot.getHeadingRadians());
            robot.setTurnRight(angle);
        }
        robot.setAhead(100);
    }
}